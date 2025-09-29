 package vn.com.techzone.model.dto;

import lombok.Data;

@Data
public class CategoryDTO {
	private Long id;
	private String name;
	private ProductDTO products;
}
