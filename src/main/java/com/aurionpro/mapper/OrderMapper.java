package com.aurionpro.mapper;

import java.time.Instant;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.aurionpro.entity.Customer;
import com.aurionpro.entity.Order;
import com.aurionpro.model.OrdersDto;

@Component
public class OrderMapper {

	public Order toEntity(OrdersDto orderDto, Customer customer, boolean isUpdated,Order order) {
		if(isUpdated) {
			order.setUpdatedOn(Instant.now());
		}else {
			order.setCreatedOn(Instant.now());
			order.setOrderDate(new Date());
		}
		order.setAmount(orderDto.getAmount());
		order.setDeleted(false);
		order.setOrderName(orderDto.getOrderName());
		order.setCustomer(customer);
		return order;
	}
	
	public OrdersDto toDto(Order order) {
		OrdersDto ordersDto = new OrdersDto();
		ordersDto.setAmount(order.getAmount());
		ordersDto.setUpdatedOn(order.getUpdatedOn());
		ordersDto.setCustomerId(order.getCustomer().getId());
		ordersDto.setCreatedOn(order.getCreatedOn());
	    ordersDto.setDeleted(order.isDeleted());
		ordersDto.setOrderDate(order.getOrderDate());
		ordersDto.setOrderName(order.getOrderName());
	    ordersDto.setId(order.getId());  

		return ordersDto;
	}
	
	public Page<OrdersDto> toDtos(Page<Order> pages) {
		return pages.map(order -> {
			OrdersDto ordersDto = new OrdersDto();
			ordersDto.setAmount(order.getAmount());
			ordersDto.setCreatedOn(order.getCreatedOn());
			ordersDto.setDeleted(order.isDeleted());
			ordersDto.setUpdatedOn(order.getUpdatedOn());
			ordersDto.setCustomerId(order.getCustomer().getId());
			ordersDto.setOrderDate(order.getOrderDate());
			ordersDto.setOrderName(order.getOrderName());
		    ordersDto.setId(order.getId()); 
			return ordersDto;
		});
	}
}
