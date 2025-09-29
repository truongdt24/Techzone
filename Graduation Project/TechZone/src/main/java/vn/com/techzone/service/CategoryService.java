package vn.com.techzone.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.com.techzone.model.dto.CategoryDTO;
import vn.com.techzone.model.entity.Categories;
import vn.com.techzone.repository.CategoryRepository;

@Service
public class CategoryService {
	@Autowired
	private ModelMapper mapper;

	@Autowired
	private CategoryRepository categoryRepository;

	public CategoryDTO convertCategoryDTO(Categories categories) {
		return mapper.map(categories, CategoryDTO.class);
	}
	
	public List<CategoryDTO> findAll() {
		return categoryRepository.findAll().stream()
				.map(this::convertCategoryDTO)
				.collect(Collectors.toList());
	}
}
