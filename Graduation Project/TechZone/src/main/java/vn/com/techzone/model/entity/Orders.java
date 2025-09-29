package vn.com.techzone.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    private Date date;
    private BigDecimal total;
    private String status;

    @OneToMany(mappedBy = "orders")
    private List<OrderDetails> orderDetails;

    @ManyToOne
    @JoinColumn(name = "username")
    private Accounts accounts;

    @ManyToOne
    @JoinColumn(name = "payments")
    private Payments payments;
}
