package org.Inventory.service;
import org.Inventory.model.*;
import java.util.*;
public class InventoryService {
    private final Map<Product , Integer> stock = new HashMap<>();
    private final List<StockMovement> history = new ArrayList<>();

    public void addStock(Product product , int quantity ){
        validateQuantity(quantity);

         stock.put(product, stock.getOrDefault(product, 0 )+ quantity);
         history.add(new StockMovement(product, quantity));

    }
    public void removeStock(Product product , int quantity){
        validateQuantity(quantity);

        int current = stock.getOrDefault(product, 0);

        if(quantity > current){
            throw new IllegalArgumentException("not enough stock");
        }
        stock.put(product , current - quantity);
        history.add(new StockMovement(product, -quantity));
    }
    public int getStock(Product product){
        return stock.getOrDefault(product, 0);
    }

    public Map<Product, Integer> getALLStock() {
        return Collections.unmodifiableMap(stock);
    }
    public List<StockMovement> getHistory(){
        return Collections.unmodifiableList(history);
    }
    private void validateQuantity(int quantity){
        if (quantity <=0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }
}
