package vn.com.techzone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.techzone.model.entity.Authorities;
import vn.com.techzone.repository.AuthorityRepository;

import java.util.List;

@Service
public class AuthorityService {
    @Autowired
    private AuthorityRepository authorityRepository;

    public List<Authorities> findAll() {
        return authorityRepository.findAll();
    }
}
