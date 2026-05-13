package jp.co.developersb.entity.chapter6_entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "productinfo6")
public class ProductInfo6 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Min(0)
    @Column(nullable = false)
    private Integer price;

    @Min(0)
    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private boolean published;

    public ProductInfo6() {
    }

    public ProductInfo6(String name, Integer price, boolean published) {
        this(name, price, 0, published);
    }

    public ProductInfo6(String name, Integer price, Integer stock, boolean published) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.published = published;
    }
}
