package vn.com.techzone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.com.techzone.model.entity.OrderDetails;
import vn.com.techzone.repository.OrderDetailRepository;

@Service
public class OrderDetailService {
	@Autowired
	private OrderDetailRepository orderDetailRepository;

	public void save(OrderDetails orderDetails) {
		orderDetailRepository.save(orderDetails);
	}
}
