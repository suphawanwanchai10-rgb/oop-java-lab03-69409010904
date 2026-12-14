/**
 * Tests Inheritance, super(), Method Overriding, and polymorphic OrderCart
 * containing both Beverage and Bakery items.
 */
public class Main {
    public static void main(String[] args) {
        OrderCart cart = new OrderCart("ORD-2026-003");

        // Create Beverage and Bakery objects using inheritance & super()
        Beverage icedLatte = new Beverage("B001", "Iced Latte", 65.0, "Coffee", 50, true);
        Beverage hotMatcha = new Beverage("B002", "Hot Matcha", 60.0, "Tea", 0, false);
        Bakery croissant = new Bakery("K001", "Croissant", 75.0, "Bakery", true);
        Bakery brownie = new Bakery("K002", "Chocolate Brownie", 85.0, "Bakery", false);

        System.out.println("=== 1. ทดสอบ Overridden displayInfo() และ calculatePrice() ===");
        icedLatte.displayInfo();
        System.out.println();
        hotMatcha.displayInfo();
        System.out.println();
        croissant.displayInfo();
        System.out.println();
        brownie.displayInfo();

        System.out.println();
        System.out.println("=== 2. เพิ่มทั้ง Beverage และ Bakery ลงใน OrderCart เดียวกัน ===");
        cart.addItem(icedLatte);
        cart.addItem(hotMatcha);
        cart.addItem(croissant);
        cart.addItem(brownie);

        System.out.println();
        System.out.println("=== 3. ทดสอบลบรายการออก 1 รายการ (K002) ===");
        cart.removeItem("K002");

        System.out.println();
        System.out.println("=== 4. พิมพ์ใบเสร็จ (รวมค่าเครื่องดื่มเย็น +5.00 บาท) ===");
        cart.printReceipt();
    }
}
