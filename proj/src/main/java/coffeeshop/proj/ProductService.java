package coffeeshop.proj;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import coffeeshop.proj.model.Product;


@Service
public class ProductService{

    private ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public ArrayList<Product> findAllProducts(){
        return(ArrayList<Product>) productRepository.findAll();
    }

    public ArrayList<Product> findProduct(String product){
        return productRepository.findByProduct(product);
    }

    public void addProduct(String product, double price, String category){
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(product, price, category));
        for (Product prod : products){
            productRepository.save(prod);
        }

    }

     public void deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
             throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product with id " + id + " not found"
        );
        }

        productRepository.deleteById(id);
    }
}