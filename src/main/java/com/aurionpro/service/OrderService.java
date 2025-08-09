package com.aurionpro.service;


import org.springframework.data.domain.Page;

import com.aurionpro.entity.Customer;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.model.OrdersDto;

public interface OrderService {

	OrdersDto addOrder(OrdersDto ordersDto,Customer customer) throws CustomerException;
	OrdersDto updateOrder(Long orderId, OrdersDto ordersDto,Customer customer) throws CustomerException;
	void deleteOrder(Long orderId) throws CustomerException;
	OrdersDto viewOrder(Long orderId) throws CustomerException;
	Page<OrdersDto> getAllorders(int page, int size, String sortBy, String sortDir);

}
