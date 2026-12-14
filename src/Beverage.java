/**
 * Subclass of MenuItem representing a beverage with sweetness level and iced surcharge.
 */
public class Beverage extends MenuItem {
    private static final double ICED_SURCHARGE = 5.0;

    private int sweetnessLevel;
    private boolean isIced;

    /**
     * Default constructor initializing a hot beverage at 100% sweetness.
     */
    public Beverage() {
        super();
        this.sweetnessLevel = 100;
        this.isIced = false;
    }

    /**
     * Parameterized constructor calling super() and setting beverage options.
     *
     * @param itemId         unique menu item code
     * @param itemName       display name of the beverage
     * @param price          base unit price in THB
     * @param category       menu category (e.g., Coffee, Tea)
     * @param sweetnessLevel sweetness percentage (0 to 100)
     * @param isIced         true for iced (+5 THB surcharge), false for hot
     */
    public Beverage(String itemId, String itemName, double price, String category,
                    int sweetnessLevel, boolean isIced) {
        super(itemId, itemName, price, category);
        setSweetnessLevel(sweetnessLevel);
        setIced(isIced);
    }

    public int getSweetnessLevel() {
        return sweetnessLevel;
    }

    /**
     * Sets sweetness level between 0 and 100 percent.
     *
     * @param sweetnessLevel sweetness percentage (e.g., 0, 50, 100)
     */
    public void setSweetnessLevel(int sweetnessLevel) {
        if (sweetnessLevel < 0 || sweetnessLevel > 100) {
            System.out.printf(
                "[Warning] ระดับความหวานของ \"%s\" ไม่ถูกต้อง (%d%%) — ตั้งค่าเริ่มต้นเป็น 100%%%n",
                itemName, sweetnessLevel
            );
            this.sweetnessLevel = 100;
            return;
        }
        this.sweetnessLevel = sweetnessLevel;
    }

    public boolean isIced() {
        return isIced;
    }

    public void setIced(boolean isIced) {
        this.isIced = isIced;
    }

    /**
     * Calculates net price by adding 5 THB when ordered iced.
     *
     * @return net beverage price in THB
     */
    @Override
    public double calculatePrice() {
        return super.calculatePrice() + (isIced ? ICED_SURCHARGE : 0.0);
    }

    /**
     * Displays beverage details including hot/iced status, sweetness level, and net price.
     */
    @Override
    public void displayInfo() {
        String serveType = isIced ? "เย็น +5.00 บาท" : "ร้อน";
        System.out.printf("[%s] %s (%s - %s) | ความหวาน: %d%%%nราคาสุทธิ: %.2f บาท%n",
            itemId, itemName, category, serveType, sweetnessLevel, calculatePrice());
    }
}
