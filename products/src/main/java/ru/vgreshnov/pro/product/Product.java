package ru.vgreshnov.pro.product;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import ru.vgreshnov.pro.user.User;

@Entity
@Table(name = "products")
@Data
@ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String acc;
    private Double balance;

    private String typeProduct;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Product(String acc, Double balance, String typeproduct, Long userid) {
        this.acc = acc;
        this.balance = balance;
        this.typeProduct = typeProduct;
        this.user = user;
    }

    public Product() {
    }
}
