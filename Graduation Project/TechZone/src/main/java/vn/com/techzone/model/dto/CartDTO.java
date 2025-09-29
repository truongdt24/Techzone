package vn.com.techzone.model.dto;

import java.math.BigDecimal;

import lombok.Data;
import vn.com.techzone.model.entity.Products;

@Data
public class CartDTO {
	private Long id;
	private String name;
	private BigDecimal price;
	private Integer quantity;
	private BigDecimal total;
	private String photo;
	private Products products;
}
