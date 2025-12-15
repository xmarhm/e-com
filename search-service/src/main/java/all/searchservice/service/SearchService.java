package all.searchservice.service;

import all.searchservice.model.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    @Autowired
    private RestTemplate restTemplate;

    // URL du catalogue-service
    private static final String CATALOGUE_URL = "http://localhost:8080/catalogue/products";

    private List<ProductDTO> loadAllProducts() {
        ProductDTO[] tab = restTemplate.getForObject(CATALOGUE_URL, ProductDTO[].class);
        if (tab == null) return List.of();
        return Arrays.asList(tab);
    }

    public List<ProductDTO> searchByName(String keyword) {
        return loadAllProducts().stream()
                .filter(p -> p.getName() != null &&
                        p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<ProductDTO> filterByPrice(double min, double max) {
        return loadAllProducts().stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> filterByCategory(String category) {
        return loadAllProducts().stream()
                .filter(p -> p.getCategory() != null &&
                        p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
}
