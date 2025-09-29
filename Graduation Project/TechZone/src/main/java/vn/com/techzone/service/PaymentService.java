package vn.com.techzone.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Payments;
import vn.com.techzone.repository.PaymentRepository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class PaymentService {
	@Autowired
	private PaymentRepository paymentRepository;

    @Autowired
    private CartService cartService;

    public void save(Accounts account, String fullname, String email, String phone, String address, String method) {
        List<CartDTO> cart = cartService.findAllByUsername(account);

        BigDecimal total = cartService.calculateTotal(account);
        Payments payments = new Payments();
        payments.setAccounts(account);
        payments.setFullname(fullname);
        payments.setPhone(phone);
        payments.setEmail(email);
        payments.setAddress(address);
        payments.setMethod(method);
        payments.setAmount(total);
        payments.setDate(new Timestamp(System.currentTimeMillis()));

        paymentRepository.save(payments);
    }

    public List<Payments> findAll() {
        return paymentRepository.findAll();
    }

    public Payments findById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public List<Payments> findByAccount(Accounts account) {
        return paymentRepository.findByAccounts(account);
    }
}
