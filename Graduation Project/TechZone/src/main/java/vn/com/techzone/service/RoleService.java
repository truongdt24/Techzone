package vn.com.techzone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.techzone.model.entity.Roles;
import vn.com.techzone.repository.RoleRepository;

import java.util.List;

@Service
public class RoleService {
    @Autowired
    private RoleRepository roleRepository;

    public List<Roles> findAll() {
        return roleRepository.findAll();
    }
}
