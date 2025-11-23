package inspringboot.capstone1jpa.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@Table
@NoArgsConstructor
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotNull(message = "Product ID cannot be empty")
    @Column(columnDefinition = "varchar(10) not null")
    private Integer productid;

    @NotNull(message = "Merchant ID cannot be empty")
    @Pattern(regexp = "^[0-9]+$", message = "Merchant ID must contain only numbers")
    @Column(columnDefinition = "varchar(10) not null")
    private Integer merchantid;

    @NotNull(message = "Stock cannot be null")
    @Min(value = 10, message = "Stock must be at least 10")
    @Column(columnDefinition = "int not null")
    private int stock;
}
