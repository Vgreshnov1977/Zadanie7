package ru.vgreshnov.pro.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public void create(@RequestParam String acc,
                       @RequestParam Double balance,
                       @RequestParam String typeProduct,
                       @RequestParam String name)
    {
        productService.create(acc, balance, typeProduct, name);
    }

    @DeleteMapping
    public void delete(@RequestParam("acc") String acc) {
        productService.delete(acc);
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll() {
        productService.deleteAll();
    }

    @PatchMapping
    public void update(@RequestParam("acc") String acc, @RequestParam("name") String name) {
        productService.update(acc, name);
    }

    @PatchMapping("/billing")
    public void updateBalance(@RequestParam("acc") String acc, @RequestParam("balance") Double balance) {
        productService.updateBalance(acc, balance);
    }

    @GetMapping
    public Product find(@RequestParam("acc") String acc) {
        return productService.find(acc);
    }

    @GetMapping("/findAllByName")
    public List<Product> findAllByName(@RequestParam("name") String name) {
        return productService.findAllByName(name);
    }

    @GetMapping("/findAll")
    public List<Product> findAll() {
        return productService.findAll();
    }
}
