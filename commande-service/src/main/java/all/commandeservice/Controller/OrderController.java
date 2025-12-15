package all.commandeservice.Controller;

import all.commandeservice.model.Order;
import all.commandeservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/cart")
    public Order getCart() {
        return orderService.getCart();
    }

    @PostMapping("/add")
    public String addItem(@RequestParam int productId,
                          @RequestParam String name,
                          @RequestParam double price,
                          @RequestParam int quantity) {
        return orderService.addItem(productId, name, price, quantity);
    }

    @PutMapping("/update/{index}")
    public String updateItem(@PathVariable int index,
                             @RequestParam int quantity) {
        return orderService.updateItem(index, quantity);
    }

    @DeleteMapping("/delete/{index}")
    public String deleteItem(@PathVariable int index) {
        return orderService.removeItem(index);
    }

    @PostMapping("/confirm")
    public String confirm() {
        return orderService.confirmOrder();
    }
}

