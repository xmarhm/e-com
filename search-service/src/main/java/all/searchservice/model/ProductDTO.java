package all.searchservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private int id;
    private String name;
    private String description;
    private double price;

    private String category;
    private String brand;
    private int stock;
    private String imageUrl;
}
