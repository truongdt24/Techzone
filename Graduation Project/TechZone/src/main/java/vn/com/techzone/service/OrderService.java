package vn.com.techzone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.OrderDetails;
import vn.com.techzone.model.entity.Orders;
import vn.com.techzone.model.entity.Payments;
import vn.com.techzone.repository.CartRepository;
import vn.com.techzone.repository.OrderRepository;
import vn.com.techzone.repository.PaymentRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderDetailService orderDetailService;

    @Autowired
    private PaymentService paymentService;

    public List<Orders> findAll() {
        return orderRepository.findAll();
    }

    public List<Orders> findByAccount(Accounts account) {
        return orderRepository.findByAccounts(account);
    }

    public void save(Accounts account, Payments payments) {
        List<CartDTO> cart = cartService.findAllByUsername(account);

        BigDecimal total = cartService.calculateTotal(account);

        Orders orders = new Orders();
        orders.setDate(new Date());
        orders.setTotal(total);
        orders.setStatus("Pending");
        orders.setAccounts(account);
        orders.setPayments(payments);

        Orders saveOrder = orderRepository.save(orders);

        for (CartDTO cartItem : cart) {
            OrderDetails orderDetails = new OrderDetails();
            orderDetails.setOrders(saveOrder);
            orderDetails.setProducts(cartItem.getProducts());
            orderDetails.setQuantity(cartItem.getQuantity());
            orderDetails.setPrice(cartItem.getPrice());
            orderDetails.setTotal(cartItem.getTotal());
            orderDetailService.save(orderDetails);
        }

        cartService.clearCart(account);
    }

    public void remove(Accounts account, Long id) {
        Orders order = orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found"));
        orderRepository.deleteById(id);
    }

    public void update(Long id) {
        Orders order = orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found"));

        order.setStatus("Completed");
        orderRepository.save(order);
    }

    public Long getTotalOrders() {
        return orderRepository.count();
    }

    public BigDecimal getTotalRevenue() {
        return orderRepository.calculateTotalRevenue();
    }

    public List<Integer> getMonthlyRevenue() {
        List<Object[]> results = orderRepository.calculateMonthlyRevenue();
        List<Integer> monthlyRevenue = new ArrayList<>(Collections.nCopies(12, 0)); // Danh sách mặc định với 12 tháng

        for (Object[] row : results) {
            int month = (int) row[0];
            BigDecimal revenue = (BigDecimal) row[1];
            monthlyRevenue.set(month - 1, revenue.intValue()); // Gán giá trị vào danh sách
        }

        return monthlyRevenue.subList(5, 12);
    }

    public List<Integer> getYearlyRevenue() {
        List<Object[]> results = orderRepository.calculateYearlyRevenue();
        List<Integer> yearlyRevenue = new ArrayList<>();

        for (Object[] row : results) {
            BigDecimal revenue = (BigDecimal) row[1];
            yearlyRevenue.add(revenue.intValue());
        }

        return yearlyRevenue;
    }
}
