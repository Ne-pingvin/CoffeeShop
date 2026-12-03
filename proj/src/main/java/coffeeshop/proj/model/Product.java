package coffeeshop.proj.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "beans")

public class Product{
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column (name ="product", nullable = false)
private String product;

@Column (name ="price", nullable = false)
private double price;

@Column (name ="category", nullable = false)
private String category;

public Product(){

}
public Product(String product, double price, String category){
    this.product = product;
    this.price = price;
    this.category = category;
}

public Long getId() {
        return id;
    }

public String getProduct(){
    return product;
}
public void setProduct(String product) {
        this.product = product;
    }

public double getPrice(){
    return price;
}

public void setPrice(double price) {
        this.price = price;
    }

public String getCategory(){
    return category;
}

public void setCategory(String category) {
         this.category = category;
    }

}