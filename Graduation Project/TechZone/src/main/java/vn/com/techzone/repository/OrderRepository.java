package vn.com.techzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Orders;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long>{
    List<Orders> findByAccounts(Accounts account);

    @Query("SELECT COALESCE(SUM(o.total), 0) FROM Orders o")
    BigDecimal calculateTotalRevenue();

    @Query("SELECT MONTH(o.date) AS month, COALESCE(SUM(o.total), 0) AS revenue FROM Orders o GROUP BY MONTH(o.date) ORDER BY MONTH(o.date)")
    List<Object[]> calculateMonthlyRevenue();

    @Query("SELECT YEAR(o.date) AS year, COALESCE(SUM(o.total), 0) AS revenue FROM Orders o GROUP BY YEAR(o.date) ORDER BY YEAR(o.date)")
    List<Object[]> calculateYearlyRevenue();
}
