package coffeeshop.proj;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;

import coffeeshop.proj.model.Product;

public interface ProductRepository extends CrudRepository<Product, Long>{
    ArrayList<Product> findByProduct(String product);
}