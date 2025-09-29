package vn.com.techzone.controller.admin;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Orders;
import vn.com.techzone.model.entity.Payments;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.repository.PaymentRepository;
import vn.com.techzone.service.OrderService;
import vn.com.techzone.service.PaymentService;

import java.util.List;

@Controller
@Slf4j
@RequestMapping("/admin/order")
public class OrderAdminController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("")
    public String home(Model model) {
        List<Orders> orders = orderService.findAll();
        model.addAttribute("orders", orders);

        return "management/order";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            orderService.update(id);
            redirectAttributes.addFlashAttribute("success", "Order status updated to COMPLETED.");

            log.info("[OrderAdminController][update] [response] Update Successfully!");
        } catch (Exception e) {
            log.info("[OrderAdminController][update] [error] {}", e.getMessage(), e);
        }

        return "redirect:/admin/order";
    }
}
