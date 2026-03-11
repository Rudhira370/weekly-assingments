import java.util.*;

public class commerce {

    // productId -> stockCount
    private HashMap<String, Integer> inventory = new HashMap<>();

    // waiting list (userId -> productId) FIFO
    private LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

    public void FlashSaleInventoryManager() {
        inventory.put("IPHONE15_256GB", 100);
    }

    // Check stock availability
    public int checkStock(String productId) {
        return inventory.getOrDefault(productId, 0);
    }

    // Purchase item (thread-safe)
    public synchronized String purchaseItem(String productId, int userId) {

        int stock = inventory.getOrDefault(productId, 0);

        if (stock > 0) {
            inventory.put(productId, stock - 1);
            return "Success, " + (stock - 1) + " units remaining";
        }
        else {
            waitingList.put(userId, productId);
            return "Added to waiting list, position #" + waitingList.size();
        }
    }

    // Display waiting list
    public void showWaitingList() {
        System.out.println("Waiting List:");
        for (Map.Entry<Integer, String> entry : waitingList.entrySet()) {
            System.out.println("User " + entry.getKey() + " waiting for " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        FlashSaleInventoryManager manager = new FlashSaleInventoryManager() {
            @Override
            public boolean purchaseItem(String iphone15256GB, int i) {
                return false;
            }

            @Override
            public char[] checkStock(String iphone15256GB) {
                return new char[0];
            }

            @Override
            public void showWaitingList() {

            }
        };

        System.out.println(new StringBuilder().append("checkStock(\"IPHONE15_256GB\") → ").append(manager.checkStock("IPHONE15_256GB")).append(" units available").toString());

        System.out.println(manager.purchaseItem("IPHONE15_256GB", 12345));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 67890));

        // simulate stock finished
        for (int i = 0; i < 100; i++) {
            manager.purchaseItem("IPHONE15_256GB", i);
        }

        System.out.println(manager.purchaseItem("IPHONE15_256GB", 99999));

        manager.showWaitingList();
    }
}