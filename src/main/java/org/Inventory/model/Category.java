package org.Inventory.model;

public enum Category {
    FOOD,
    ELECTRONICS,
    CLOTHING;

    public boolean IsConsumable(){
        return this == FOOD;
    }
}

