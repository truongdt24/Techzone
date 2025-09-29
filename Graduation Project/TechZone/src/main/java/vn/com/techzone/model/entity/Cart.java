package vn.com.techzone.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "cart")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal total;
    @Temporal(TemporalType.DATE)
    private Date date;
    private String photo;

    @ManyToOne
    @JoinColumn(name = "products")
    private Products products;

    @ManyToOne
    @JoinColumn(name = "username")
    private Accounts username;
}
