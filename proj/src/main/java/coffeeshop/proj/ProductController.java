package coffeeshop.proj;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import coffeeshop.proj.model.Product;

@RestController 
public class ProductController{

    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/products")
    public ArrayList<Product> getAllProducts() {
        if(productService.findAllProducts() == null){
        System.out.println("Nothing is aded");
    }
    return productService.findAllProducts();

    }
    @GetMapping("/products/{product}")
    public ArrayList<Product> getProduct(String product) {
        return productService.findProduct(product);
    }
    @PostMapping("/products")
    public String addProduct(String product, double price, String category) {

        try{productService.addProduct(product, price, category);}
        catch (Exception e){
         return "wrong";
      }
       
       return product + " " + category +" " + price ;

    }
    @DeleteMapping ("/products/{id}")
    public String deleteProductById(Long id) {
        try{productService.deleteProduct(id);}
        catch (Exception e){
         return "no";
      }
    
       return "deleted" ;
    }
    
    
}