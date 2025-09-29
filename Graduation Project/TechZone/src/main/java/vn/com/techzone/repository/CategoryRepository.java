package vn.com.techzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Categories;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Long>{
}
