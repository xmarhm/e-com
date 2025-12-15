package all.catalogueservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    private int id;

    private String name;

    private String description;
    private double price;
    private String category;
    private String brand;
    private int stock;
    private String imageUrl;
}
