package vn.com.techzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Payments;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payments, Long>{
    List<Payments> findByAccounts(Accounts account);
}
