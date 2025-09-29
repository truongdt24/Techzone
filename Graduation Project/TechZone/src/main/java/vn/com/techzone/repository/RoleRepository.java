package vn.com.techzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Roles;

@Repository
public interface RoleRepository extends JpaRepository<Roles, String>{
    Roles findByName(String roleName);
}
