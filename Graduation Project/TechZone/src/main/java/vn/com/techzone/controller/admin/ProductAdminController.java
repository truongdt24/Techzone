package vn.com.techzone.controller.admin;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.com.techzone.model.dto.CategoryDTO;
import vn.com.techzone.model.dto.ProductDTO;
import vn.com.techzone.service.CategoryService;
import vn.com.techzone.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import vn.com.techzone.service.UploadService;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/admin/product")
public class ProductAdminController {
    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UploadService uploadService;

    @GetMapping("")
    public String home(Model model) {
        try {
            List<ProductDTO> products = productService.findAll();
            model.addAttribute("products", products);

            ProductDTO product = new ProductDTO();
            model.addAttribute("product", product);

            List<CategoryDTO> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

            log.info("[ProductAdminController][home] [response] Find all successfully!");
        } catch(Exception ex) {
            log.error("[ProductAdminController][home] [error] {}", ex.getMessage(), ex);
        }

        return "management/product";
    }

    @PostMapping("/add")
    public String add(
            Model model,
            RedirectAttributes redirectAttributes,
            @ModelAttribute("product") ProductDTO product,
            @RequestParam("photo_file") MultipartFile file
    ) {
        try {
            boolean productExists = productService.existsByName(product.getName());
            if (productExists) {
                redirectAttributes.addFlashAttribute("fail", "Product already exists!");

                List<ProductDTO> products = productService.findAll();
                model.addAttribute("products", products);

                List<CategoryDTO> categories = categoryService.findAll();
                model.addAttribute("categories", categories);

                return "redirect:/admin/product";
            }

            if (!file.isEmpty()) {
                File saveFile = uploadService.save(file, "product");
                String photoFileName = saveFile.getName();
                product.setPhoto(photoFileName);
            }

            productService.save(product);

            List<ProductDTO> products = productService.findAll();
            model.addAttribute("products", products);

            List<CategoryDTO> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

            redirectAttributes.addFlashAttribute("success", "Add Product Successfully!");
            log.info("[ProductAdminController][add] [response] Add Product Successfully!");
        } catch (Exception ex) {
            log.error("[ProductAdminController][add] [error] {}", ex.getMessage(), ex);
        }

        return "redirect:/admin/product";
    }

    @GetMapping ("/remove/{id}")
    public String remove(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            ProductDTO products = productService.findById(id);
            String uploadDir = System.getProperty("user.dir") + "/upload/product/";
            File file = new File(uploadDir + products.getPhoto());

            if(file.exists() && file.isFile()) {
                if(file.delete()){
                    log.info("[ProductAdminController][remove] [response] Deleted file: {}", file.getAbsolutePath());
                } else {
                    log.warn("[ProductAdminController][remove] [warning] Failed to delete file: {}", file.getAbsolutePath());
                }
            } else {
                log.warn("[ProductAdminController][remove] [warning] File does not exist: {}", file.getAbsolutePath());
            }

            productService.remove(id);

            redirectAttributes.addFlashAttribute("success", "Remove Product Successfully!");
            log.info("[ProductAdminController][remove] [response] Remove Product Successfully!");
        } catch (Exception ex) {
            log.error("[ProductAdminController][remove] [error] {}", ex.getMessage(), ex);
        }

        return "redirect:/admin/product";
    }

    @PostMapping("/update/{id}")
    public String update(
            Model model,
            RedirectAttributes redirectAttributes,
            @PathVariable("id") Long id,
            @ModelAttribute("product") ProductDTO product
    ) {
        try {
            productService.update(id, product);

            redirectAttributes.addFlashAttribute("success", "Update Product Successfully!");
            log.info("[ProductAdminController][update] [response] Update Product Successfully!");
        } catch (Exception ex) {
            log.error("[ProductAdminController][update] [error] {}", ex.getMessage(), ex);
        }

        return "redirect:/admin/product";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable("id") Long id, Model model) {
        try {
            ProductDTO product = productService.findById(id);
            model.addAttribute("product", product);

            List<ProductDTO> products = productService.findAll();
            model.addAttribute("products", products);

            List<CategoryDTO> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

            log.info("[ProductAdminController][view] [response] Find By Id Successfully!");
        } catch(Exception ex) {
            log.error("[ProductAdminController][view] [error] {}", ex.getMessage(), ex);
        }

        return "management/product";
    }

    @GetMapping("/reset")
    public String reset(Model model) {
        return "redirect:/admin/product";
    }
}
