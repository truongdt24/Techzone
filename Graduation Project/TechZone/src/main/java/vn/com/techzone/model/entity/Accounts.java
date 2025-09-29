package vn.com.techzone.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "accounts")
public class Accounts {
    @Id
    private String username;
    private String password;
    private String fullname;
    private String email;
    private String phone;
    private String avatar;

    @OneToMany(mappedBy = "accounts")
    private List<Orders> orders;

    @OneToMany(mappedBy = "username")
    private List<Cart> carts;

    @OneToMany(mappedBy = "accounts")
    private List<Payments> payments;

    @OneToMany(mappedBy = "accounts", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Authorities> authorities;
}
