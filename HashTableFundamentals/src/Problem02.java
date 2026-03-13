import java.util.*;

class FlashSaleInventory {

    private HashMap<String, Integer> stock = new HashMap<>();
    private LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int available = stock.getOrDefault(productId, 0);

        if (available > 0) {
            stock.put(productId, available - 1);
            return "Success. Remaining: " + (available - 1);
        } else {
            waitingList.put(userId, productId);
            return "Added to waiting list";
        }
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}