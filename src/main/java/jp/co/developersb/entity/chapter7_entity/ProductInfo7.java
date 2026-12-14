package jp.co.developersb.entity.chapter7_entity;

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
@Table(name = "medication_records")
public class ProductInfo7 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String recordDate;

    @Min(0)
    @Column(nullable = false)
    private Integer morningTaken;

    @Min(0)
    @Column(nullable = false)
    private Integer noonTaken;

    @Column(nullable = false)
    private boolean nightTaken;
    private String memo;

    public ProductInfo7() {
    }

    public ProductInfo7(String recordDate, Integer morningTaken, boolean nightTaken) {
        this(recordDate, morningTaken, 0, nightTaken);
    }

    public ProductInfo7(String recordDate, Integer morningTaken, Integer noonTaken, boolean nightTaken) {
        this.recordDate = recordDate;
        this.morningTaken = morningTaken;
        this.noonTaken = noonTaken;
        this.nightTaken = nightTaken;
    }
}
