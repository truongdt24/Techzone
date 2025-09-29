package vn.com.techzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Authorities;

@Repository
public interface AuthorityRepository extends JpaRepository<Authorities, Integer>{

    Authorities findById(Long id);

    Authorities findByAccounts(Accounts accounts);
}
