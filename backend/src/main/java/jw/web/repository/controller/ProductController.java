package jw.web.repository.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jw.web.Product;
import jw.web.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("api")
public class ProductController
{
    @Autowired
    private ProductRepository productRepo;

    @GetMapping("/product")
    public Optional<Product> getProduct(@RequestParam("id") final Long id)
    {
        return productRepo.findById(id);
    }

    @GetMapping("/products")
    public List<Product> getProductsByIds()
    {
        return productRepo.findAll();
    }

    @GetMapping("/category/products")
    public List<Product> findProductsByCategoryId(@RequestParam("categoryId") final Long id)
    {
        log.info("Load Category id, {}", id);
        return productRepo.findProductsByCategoryId(id);

    }
}
