package org.Inventory.model;
import java.time.LocalDateTime;
public class StockMovement {

    private final Product product;
    private final int quantity;
    private final LocalDateTime timestamp;

    public StockMovement(Product product , int quantity){
        this.product = product;
        this.quantity = quantity;
        this.timestamp = LocalDateTime.now();
    }

    public Product getProduct(){return product;}
    public int getQuantity(){return quantity;}
    public LocalDateTime getTimeStamp(){ return timestamp;}

    @Override
    public String toString(){
        return product + " | qty=" + quantity + " | at " + timestamp;
    }

}
