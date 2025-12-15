package all.commandeservice.service;

import all.commandeservice.model.Order;
import all.commandeservice.model.OrderItem;
import all.commandeservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;


    private Order currentCart;

    private Order getOrCreateCart() {
        if (currentCart == null) {
            currentCart = new Order();
            currentCart.setDate(LocalDateTime.now());
            currentCart.setStatus("DRAFT");
            currentCart.setItems(new ArrayList<>());
            currentCart.setTotalAmount(0.0);
        }
        return currentCart;
    }

    public Order getCart() {
        return getOrCreateCart();
    }

    public String addItem(int productId, String productName, double unitPrice, int quantity) {
        Order cart = getOrCreateCart();

        OrderItem item = new OrderItem();
        item.setProductId(productId);
        item.setProductName(productName);
        item.setUnitPrice(unitPrice);
        item.setQuantity(quantity);
        item.setSubTotal(unitPrice * quantity);

        cart.getItems().add(item);
        recalcTotal(cart);

        return "Produit ajouté au panier";
    }

    public String updateItem(int index, int quantity) {
        Order cart = getOrCreateCart();
        if (index < 0 || index >= cart.getItems().size()) {
            return "Ligne de panier introuvable";
        }
        OrderItem item = cart.getItems().get(index);
        item.setQuantity(quantity);
        item.setSubTotal(item.getUnitPrice() * quantity);
        recalcTotal(cart);
        return "Quantité mise à jour";
    }

    public String removeItem(int index) {
        Order cart = getOrCreateCart();
        if (index < 0 || index >= cart.getItems().size()) {
            return "Ligne de panier introuvable";
        }
        cart.getItems().remove(index);
        recalcTotal(cart);
        return "Produit supprimé du panier";
    }

    public String confirmOrder() {
        Order cart = getOrCreateCart();

        String urlBase = "http://localhost:8080/catalogue/product/";

        // 1) Mise à jour automatique du stock
        for (OrderItem item : cart.getItems()) {

            String url = urlBase + item.getProductId() + "/decreaseStock?quantity=" + item.getQuantity();

            Boolean ok = restTemplate
                    .exchange(url, HttpMethod.PUT, null, Boolean.class)
                    .getBody();

            if (ok == null || !ok) {
                return "Échec : stock insuffisant pour le produit ID " + item.getProductId();
            }
        }

        // 2) Sauvegarde de la commande
        cart.setStatus("CONFIRMED");
        cart.setDate(LocalDateTime.now());
        orderRepository.save(cart);

        // 3) Vider le panier
        currentCart = null;

        return "Commande confirmée et stock mis à jour automatiquement";
    }


    private void recalcTotal(Order cart) {
        double total = cart.getItems().stream()
                .mapToDouble(OrderItem::getSubTotal)
                .sum();
        cart.setTotalAmount(total);
    }
}
