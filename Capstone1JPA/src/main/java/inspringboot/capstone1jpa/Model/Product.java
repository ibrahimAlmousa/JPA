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
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @NotEmpty(message = "Name cannot be empty")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
    @Size(min = 3, max = 25, message = "Name must be at least 3 characters")
    @Column(columnDefinition = "varchar(25) not null")
    private String name;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Price must have up to 2 decimal places")
    @Column(columnDefinition = "double not null")
    private double price;

    @NotEmpty(message = "Category ID cannot be empty")
    @Pattern(regexp = "^[0-9]+$", message = "Category ID must contain only numbers")
    @Size(min = 1, max = 10, message = "Category ID must be between 1 and 10 digits")
    @Column(columnDefinition = "varchar(10) not null")
    private Integer categoryID;
}
