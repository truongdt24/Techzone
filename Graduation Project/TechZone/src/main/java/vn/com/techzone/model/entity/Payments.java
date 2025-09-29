package vn.com.techzone.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Payments")
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private String method;
    @Temporal(TemporalType.TIMESTAMP)
    private Timestamp date;
    private String email;
    private String phone;
    private String address;
    private String fullname;

    @OneToMany(mappedBy = "payments")
    private List<Orders> orders;

    @ManyToOne
    @JoinColumn(name = "username")
    private Accounts accounts;
}
