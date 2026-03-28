package com.klu.springmvc;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/addproduct")
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    @GetMapping("/products/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/products/filter")
    public List<Product> filter(@RequestParam double min,
                                @RequestParam double max) {
        return repo.findByPriceBetween(min, max);
    }

    @GetMapping("/products/sort")
    public List<Product> sort() {
        return repo.sortByPrice();
    }
}