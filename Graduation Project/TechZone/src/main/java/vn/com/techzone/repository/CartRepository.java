package vn.com.techzone.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Cart;
import vn.com.techzone.model.entity.Products;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long>{
    List<Cart> findAllByUsername(Accounts accounts);
    Optional<Cart> findByProductsAndUsername(Products products, Accounts accounts);
}
