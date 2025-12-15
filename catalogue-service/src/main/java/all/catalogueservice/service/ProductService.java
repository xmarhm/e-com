package all.catalogueservice.service;

import all.catalogueservice.model.Product;
import all.catalogueservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public String add(Product p) {
        repo.save(p);
        return "Produit ajouté avec succès !";
    }

    public String update(int id, Product updatedProduct) {

        if (!repo.existsById(id)) {
            return "Produit introuvable !";
        }

        updatedProduct.setId(id);
        repo.save(updatedProduct);

        return "Produit mis à jour avec succès !";
    }

    public String delete(int id) {
        if (!repo.existsById(id)) {
            return "Produit introuvable !";
        }
        repo.deleteById(id);
        return "Produit supprimé avec succès !";
    }

    public boolean decreaseStock(int id, int quantity) {
        Product p = repo.findById(id).orElse(null);
        if (p == null) return false;

        if (p.getStock() < quantity) return false;

        p.setStock(p.getStock() - quantity);
        repo.save(p);
        return true;
    }


}
