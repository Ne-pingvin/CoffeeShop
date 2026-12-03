package coffeeshop.proj;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import coffeeshop.proj.model.Product;

public interface ProductRepository extends CrudRepository<Product, Long>{
    List<Product> findAll(String product); 
    List<Product> findByProduct(String product);
    Product save(String product);
    Product delete(String product);
    
}