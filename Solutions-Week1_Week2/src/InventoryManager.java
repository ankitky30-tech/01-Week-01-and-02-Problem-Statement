import java.util.*;

class InventoryManager {

    private Map<String, Integer> stock = new HashMap<>();
    private Map<String, Queue<Integer>> waitingList = new HashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waitingList.put(productId, new LinkedList<>());
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int currentStock = stock.getOrDefault(productId, 0);

        if (currentStock > 0) {
            stock.put(productId, currentStock - 1);
            return "Success, remaining: " + (currentStock - 1);
        } else {
            Queue<Integer> queue = waitingList.get(productId);
            queue.add(userId);
            return "Added to waiting list. Position: " + queue.size();
        }
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();
        manager.addProduct("IPHONE15_256GB", 2);

        System.out.println(manager.purchaseItem("IPHONE15_256GB", 123));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 456));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 789));
    }
}