import javax.swing.*;
import java.util.ArrayList;

public class OnlineLostFoundPortalGUI {

    // Item class to store details
    static class Item {
        String itemName, description, location, contact;
        boolean isLost;

        Item(String itemName, String description, String location, String contact, boolean isLost) {
            this.itemName = itemName;
            this.description = description;
            this.location = location;
            this.contact = contact;
            this.isLost = isLost;
        }
    }

    static ArrayList<Item> items = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            String[] options = {"Report Lost Item", "Report Found Item", "Search Item",
                                "View All Items", "Exit"};

            int choice = JOptionPane.showOptionDialog(null,
                    "Welcome to Online Lost & Found Portal",
                    "Lost & Found System",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);

            switch (choice) {
                case 0 -> reportItem(true);
                case 1 -> reportItem(false);
                case 2 -> searchItem();
                case 3 -> viewAllItems();
                case 4, JOptionPane.CLOSED_OPTION -> {
                    JOptionPane.showMessageDialog(null,"Thank you! Exiting...");
                    System.exit(0);
                }
                default -> JOptionPane.showMessageDialog(null,"Invalid Choice");
            }
        }
    }

    static void reportItem(boolean lostStatus) {
        String name = JOptionPane.showInputDialog("Enter Item Name:");
        if (name == null) return;

        String desc = JOptionPane.showInputDialog("Enter Description:");
        String loc = JOptionPane.showInputDialog("Enter Location:");
        String contact = JOptionPane.showInputDialog("Enter Contact Details:");

        items.add(new Item(name, desc, loc, contact, lostStatus));
        JOptionPane.showMessageDialog(null,(lostStatus ? "Lost" : "Found") + " item reported successfully!");
    }

    static void searchItem() {
        String searchName = JOptionPane.showInputDialog("Enter item name to search:");
        if (searchName == null) return;

        StringBuilder result = new StringBuilder();
        for (Item i : items) {
            if (i.itemName.equalsIgnoreCase(searchName)) {
                result.append("Item: ").append(i.itemName)
                        .append("\nDesc: ").append(i.description)
                        .append("\nLocation: ").append(i.location)
                        .append("\nContact: ").append(i.contact)
                        .append("\nStatus: ").append(i.isLost ? "Lost" : "Found")
                        .append("\n\n");
            }
        }

        if (result.length() == 0)
            JOptionPane.showMessageDialog(null,"No matching item found.");
        else
            JOptionPane.showMessageDialog(null,result.toString());
    }

    static void viewAllItems() {
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(null,"No records available.");
            return;
        }

        StringBuilder result = new StringBuilder("--- All Items ---\n\n");
        for (Item i : items) {
            result.append("Item: ").append(i.itemName)
                    .append("\nDesc: ").append(i.description)
                    .append("\nLocation: ").append(i.location)
                    .append("\nContact: ").append(i.contact)
                    .append("\nStatus: ").append(i.isLost ? "Lost" : "Found")
                    .append("\n\n");
        }

        JOptionPane.showMessageDialog(null,result.toString());
    }
}
