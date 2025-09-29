package vn.com.techzone.controller.admin;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import vn.com.techzone.service.OrderService;
import vn.com.techzone.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/admin/dashboard")
public class DashboardController {
    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @GetMapping("")
    public String home(Model model) {
        Long totalProducts = productService.getTotalProducts();
        Long totalOrders = orderService.getTotalOrders();
        BigDecimal totalYearlyRevenue = orderService.getTotalRevenue();

        List<Integer> monthlyRevenue = orderService.getMonthlyRevenue();
        List<Integer> yearlyRevenue = orderService.getYearlyRevenue();

        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalYearlyRevenue", totalYearlyRevenue);
        model.addAttribute("monthlyRevenue", monthlyRevenue);
        model.addAttribute("yearlyRevenue", yearlyRevenue);

        return "management/dashboard";
    }
}
