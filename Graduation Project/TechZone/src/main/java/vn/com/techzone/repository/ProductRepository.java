package vn.com.techzone.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long>{
	List<Products> findByCategories_Id(Long id);
    boolean existsByName(String name);
    List<Products> findByNameContainingIgnoreCase(String name);
}
