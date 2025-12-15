package all.searchservice.controller;

import all.searchservice.model.ProductDTO;
import all.searchservice.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    // /search/byName?q=Laptop
    @GetMapping("/byName")
    public List<ProductDTO> searchByName(@RequestParam String q) {
        return searchService.searchByName(q);
    }

    // /search/byPrice?min=1000&max=5000
    @GetMapping("/byPrice")
    public List<ProductDTO> searchByPrice(@RequestParam double min,
                                          @RequestParam double max) {
        return searchService.filterByPrice(min, max);
    }

    // /search/byCategory?category=Informatique
    @GetMapping("/byCategory")
    public List<ProductDTO> searchByCategory(@RequestParam String category) {
        return searchService.filterByCategory(category);
    }
}
