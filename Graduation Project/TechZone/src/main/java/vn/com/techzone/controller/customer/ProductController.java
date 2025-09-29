package vn.com.techzone.controller.customer;

import jdk.jfr.Category;
import vn.com.techzone.model.dto.CategoryDTO;
import vn.com.techzone.model.dto.ProductDTO;
import vn.com.techzone.model.entity.Categories;
import vn.com.techzone.service.CategoryService;
import vn.com.techzone.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public String home(Model model) {
        try {
            List<ProductDTO> products = productService.findAll();
            model.addAttribute("products", products);

            List<CategoryDTO> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

            log.info("[ProductController][home] [response] Find All Successfully!");
        } catch (Exception e) {
            log.error("[ProductController][home] [error] {}", e.getMessage(), e);
        }

        return "product/index";
    }

    @GetMapping("/{id}")
    public String findProductByCategory(@PathVariable("id") Long id, Model model) {
        try {
            List<ProductDTO> products = productService.findByCategoryId(id);
            model.addAttribute("products", products); //Show Product By Categories

            List<CategoryDTO> categories = categoryService.findAll();
            model.addAttribute("categories", categories); //Find All Categories

            model.addAttribute("selectedCategory", id); //Design focus Categories
            log.info("[ProductController][findProductByCategory] [response] Find Product By Category Successfully!");
        } catch (Exception e) {
            log.error("[ProductController][findProductByCategory] [error] {}", e.getMessage(), e);
        }

        return "product/index";
    }

    @GetMapping("/detail/{id}")
    public String findById(@PathVariable("id") Long id, Model model) {
        try {
            ProductDTO products = productService.findById(id);
            model.addAttribute("products", products); //Show Detail Product

            if (products.getCategories() != null) {
                List<ProductDTO> relatedProducts = productService.findByCategoryId(products.getCategories().getId());
                model.addAttribute("relatedProducts", relatedProducts); //Show Detail Related Product
            }

            log.info("[ProductController][findById] [response] Find By Id Successfully!");
        } catch (Exception e) {
            log.error("[ProductController][findById] [error] {}", e.getMessage(), e);
        }

        return "product/detail";
    }

    @GetMapping("/search")
    public String search(@RequestParam("name") String name, Model model) {
        try {
            List<ProductDTO> products = productService.findByName(name);
            model.addAttribute("products", products);
            model.addAttribute("name", name);

            log.info("[ProductController][search] [response] Find By Id Successfully!");
        } catch (Exception e) {
            log.error("[ProductController][search] [error] {}", e.getMessage(), e);
        }

        return "product/index";
    }
}
