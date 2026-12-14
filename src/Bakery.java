/**
 * Subclass of MenuItem representing a bakery item with warming option.
 */
public class Bakery extends MenuItem {
    private boolean isWarmed;

    /**
     * Default constructor initializing an unwarmed bakery item.
     */
    public Bakery() {
        super();
        this.isWarmed = false;
    }

    /**
     * Parameterized constructor calling super() and setting warming status.
     *
     * @param itemId   unique menu item code
     * @param itemName display name of the bakery item
     * @param price    unit price in THB
     * @param category menu category (e.g., Bakery)
     * @param isWarmed true if warmed before serving, false otherwise
     */
    public Bakery(String itemId, String itemName, double price, String category, boolean isWarmed) {
        super(itemId, itemName, price, category);
        setWarmed(isWarmed);
    }

    public boolean isWarmed() {
        return isWarmed;
    }

    public void setWarmed(boolean isWarmed) {
        this.isWarmed = isWarmed;
    }

    /**
     * Displays bakery details including warming status and net price.
     */
    @Override
    public void displayInfo() {
        String warmStatus = isWarmed ? "อุ่นร้อน" : "ไม่อุ่นร้อน";
        System.out.printf("[%s] %s (%s) | สถานะ: %s%nราคาสุทธิ: %.2f บาท%n",
            itemId, itemName, category, warmStatus, calculatePrice());
    }
}
