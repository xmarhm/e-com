package all.catalogueservice.controller;

import all.catalogueservice.model.Product;
import all.catalogueservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static java.util.UUID.*;
@RestController
@RequestMapping("/catalogue")
public class ProductController {
    @Autowired
    private ProductService productService;


    private final Path uploadDir = Paths.get("uploads");

    public ProductController() {
        try {
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }
        } catch (IOException e) {
            throw new RuntimeException("Impossible de créer le dossier upload", e);
        }
    }
    @GetMapping("/products")
    public List<Product> products() {
        return productService.getAll();
    }

    @GetMapping("/product/{id}")
    public Product get(@PathVariable int id) {
        return productService.getById(id);
    }

    @PostMapping("/add")
    public String add(@RequestBody Product p) {
        return productService.add(p);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Product p) {
        return productService.update(id, p);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return productService.delete(id);
    }
    @PutMapping("/product/{id}/decreaseStock")
    public boolean decreaseStock(@PathVariable int id, @RequestParam int quantity) {
        return productService.decreaseStock(id, quantity);
    }
    @PostMapping("/uploadImage")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fichier vide");
        }

        try {

            String originalName = StringUtils.cleanPath(file.getOriginalFilename());


            String newFileName = randomUUID() + "-" + originalName;


            Files.copy(
                    file.getInputStream(),
                    uploadDir.resolve(newFileName),
                    StandardCopyOption.REPLACE_EXISTING
            );


            String url = "http://localhost:8080/images/" + newFileName;

            return Collections.singletonMap("url", url);

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Impossible d'enregistrer l'image",
                    e
            );
        }
    }
}

