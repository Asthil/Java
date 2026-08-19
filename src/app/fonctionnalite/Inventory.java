package app.fonctionnalite;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> items;

    public Inventory() {
        items = new ArrayList<>();
    }

    public void addItem(Item item){
        items.add(item);
    }

    public void removeItem(String itemName) {
        items.removeIf(item -> item.getName().equals(itemName));
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("L'inventaire est vide");
        } else {
            System.out.println("Ouverture de l'inventaire");
            for(Item item : items) {
                System.out.println(item.getName() + "(type: " + item.getType() + " Value: " + item.getValue() + ")");
            }
        }
    }
}
