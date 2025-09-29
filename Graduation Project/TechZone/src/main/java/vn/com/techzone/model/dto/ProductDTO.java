package vn.com.techzone.model.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;

@Data
public class ProductDTO {
	private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private String photo;
    private Date date;
    private String description;
    private CategoryDTO categories;
}
