package jw.web.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.persistence.EntityNotFoundException;
import jw.web.Product;
import jw.web.repository.ProductRepository;

public class ProductService
{
    @Autowired
    ProductRepository productRepo;

    public Product getProduct(@PathVariable final long id)
    {
        return productRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found with id " + id));
    }
}
