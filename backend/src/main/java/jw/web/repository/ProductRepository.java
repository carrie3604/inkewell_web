package jw.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jw.web.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    @Query("Select p from Product p where p.category.id= :id")
    List<Product> findProductsByCategoryId(@Param(value = "id") Long id);
}
