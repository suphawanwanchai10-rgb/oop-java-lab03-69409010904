import java.util.ArrayList;
import java.util.Iterator;

/**
 * Manages an order cart storing MenuItem references polymorphically,
 * supporting both Beverage and Bakery items together.
 */
public class OrderCart {
    private String orderId;
    private final ArrayList<MenuItem> items;

    /**
     * Default constructor initializing an empty cart with a default order ID.
     */
    public OrderCart() {
        this("ORD-000");
    }

    /**
     * Parameterized constructor initializing an empty cart for the given order ID.
     *
     * @param orderId unique identifier for this order
     */
    public OrderCart(String orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    /**
     * Returns a shallow copy of the items currently in the cart.
     *
     * @return list of menu items in the cart
     */
    public ArrayList<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Adds any MenuItem (including Beverage or Bakery) to the cart.
     *
     * @param item menu item to add
     */
    public void addItem(MenuItem item) {
        if (item == null) {
            System.out.println("[Warning] ไม่สามารถเพิ่มรายการที่เป็นค่าว่าง (null) ลงในตะกร้าได้");
            return;
        }
        items.add(item);
        System.out.printf("+ เพิ่มรายการ: [%s] %s (ราคาสุทธิ %.2f บาท)%n",
            item.getItemId(), item.getItemName(), item.calculatePrice());
    }

    /**
     * Removes the first menu item matching the given itemId from the cart.
     *
     * @param itemId code of the menu item to remove
     */
    public void removeItem(String itemId) {
        if (itemId == null) {
            System.out.println("[Warning] รหัสสินค้าไม่ถูกต้อง (null)");
            return;
        }

        Iterator<MenuItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            MenuItem current = iterator.next();
            if (itemId.equals(current.getItemId())) {
                iterator.remove();
                System.out.printf("- ลบรายการ: [%s] %s ออกจากตะกร้าแล้ว%n",
                    current.getItemId(), current.getItemName());
                return;
            }
        }
        System.out.printf("[Warning] ไม่พบรหัสสินค้า \"%s\" ในตะกร้า%n", itemId);
    }

    /**
     * Calculates the grand total across all items using polymorphic calculatePrice().
     *
     * @return total price of all items in THB
     */
    public double getGrandTotal() {
        double total = 0.0;
        for (MenuItem item : items) {
            total += item.calculatePrice();
        }
        return total;
    }

    /**
     * Prints a formatted receipt listing all items and the grand total.
     */
    public void printReceipt() {
        System.out.println("====================================================");
        System.out.printf("                 RECEIPT (%s)%n", orderId);
        System.out.println("====================================================");
        if (items.isEmpty()) {
            System.out.println("  (ไม่มีรายการสินค้าในตะกร้า)");
        } else {
            int index = 1;
            for (MenuItem item : items) {
                System.out.printf("%d. ", index++);
                item.displayInfo();
            }
        }
        System.out.println("----------------------------------------------------");
        System.out.printf("จำนวนรายการทั้งหมด: %d รายการ%n", items.size());
        System.out.printf("ยอดรวมสุทธิ (Grand Total): %.2f บาท%n", getGrandTotal());
        System.out.println("====================================================");
    }
}
