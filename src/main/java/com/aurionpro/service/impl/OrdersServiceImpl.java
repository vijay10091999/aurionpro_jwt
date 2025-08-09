package com.aurionpro.service.impl;

import java.time.Instant;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.aurionpro.entity.Customer;
import com.aurionpro.entity.Order;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.mapper.OrderMapper;
import com.aurionpro.model.OrdersDto;
import com.aurionpro.repository.OrderRepository;
import com.aurionpro.service.OrderService;
import com.aurionpro.util.ValidationUtil;

@Service
public class OrdersServiceImpl implements OrderService {
	private static final Logger logger = LoggerFactory.getLogger(OrdersServiceImpl.class);

	@Autowired
	private OrderMapper orderMapper;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ValidationUtil validationUtil;

	@Override
	public OrdersDto addOrder(OrdersDto ordersDto,Customer customer) throws CustomerException {
		logger.info("Entry into addOrder()");
		Order order = orderRepository.save(orderMapper.toEntity(ordersDto, customer, false, new Order()));
		return orderMapper.toDto(order);
	}

	@Override
	public OrdersDto updateOrder(Long orderId, OrdersDto ordersDto,Customer customer) throws CustomerException {
		logger.info("Entry into updateOrder()");
		Optional<Order> updateOrder = orderRepository.findById(orderId);
		if (!updateOrder.isPresent()) {
			throw new CustomerException(
					"order id : " + orderId + "is invalid for customer id : " + ordersDto.getCustomerId());
		}
		Order order = orderRepository.save(orderMapper.toEntity(ordersDto, customer, true, updateOrder.get()));
		return orderMapper.toDto(order);
	}

	@Override
	public void deleteOrder(Long orderId) throws CustomerException {
		logger.info("Entry into deleteOrder()");
	    Order order = orderRepository.findById(orderId)
	        .orElseThrow(() -> new CustomerException("Order not found with ID: " + orderId));
	    order.setDeleted(true);
	    order.setUpdatedOn(Instant.now());
	    orderRepository.save(order);
	}

	@Override
	public OrdersDto viewOrder(Long orderId) throws CustomerException {
		logger.info("Entry into viewOrder()");
		Optional<Order> order = orderRepository.findById(orderId);
		System.out.println("order value:"+order);
		if (!order.isPresent()) {
			throw new CustomerException("order id : " + orderId + "is invalid for customer id : ");
		}
		return orderMapper.toDto(order.get());
	}

	@Override
	public Page<OrdersDto> getAllorders(int page, int size, String sortBy, String sortDir) {
		logger.info("Entry into getAllorders()");
		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pages = PageRequest.of(page, size, sort);
		return orderMapper.toDtos(orderRepository.findAll(pages));
	}


}
