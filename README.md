# oop-java-lab03-69409010904

**[Lab 03] Inheritance และ Class Diagram: แยกประเภทเครื่องดื่มและเบเกอรี**  
รหัสนักศึกษา: `69409010904`

## โครงสร้างโปรเจกต์

```text
oop-java-lab03-69409010904/
├── .gitignore
├── README.md
├── assets/
│   ├── class-diagram.png
│   └── output.png
└── src/
    ├── MenuItem.java
    ├── Beverage.java
    ├── Bakery.java
    ├── OrderCart.java
    └── Main.java
```

## แผนภาพ UML Class Diagram

![UML Class Diagram](assets/class-diagram.png)

## รายละเอียดคลาส (Inheritance & Method Overriding)

### 1. `MenuItem` (Superclass — `src/MenuItem.java`)
- ใช้ `protected` สำหรับ Attributes (`itemId`, `itemName`, `price`, `category`) เพื่อให้ Subclass สืบทอดและเข้าถึงได้
- มีเมธอด `calculatePrice()`, `calculateTotal(int quantity)` และ `displayInfo()` พร้อม Price Validation ใน `setPrice(double price)`

### 2. `Beverage extends MenuItem` (Subclass — `src/Beverage.java`)
- เพิ่ม Attributes: `sweetnessLevel` (`int`: 0–100%) และ `isIced` (`boolean`)
- เรียกใช้ `super()` / `super(itemId, itemName, price, category)` ใน Constructor
- `@Override calculatePrice()` — หาก `isIced == true` บวกเพิ่ม `5.00` บาทจากราคาปกติ
- `@Override displayInfo()` — แสดงประเภทเครื่องดื่ม (ร้อน/เย็น), ระดับความหวาน (%) และราคาสุทธิ

### 3. `Bakery extends MenuItem` (Subclass — `src/Bakery.java`)
- เพิ่ม Attribute: `isWarmed` (`boolean` — อุ่นร้อนหรือไม่)
- เรียกใช้ `super()` / `super(itemId, itemName, price, category)` ใน Constructor
- `@Override displayInfo()` — แสดงสถานะการอุ่นร้อน (`อุ่นร้อน` / `ไม่อุ่นร้อน`) และราคาสุทธิ

### 4. `OrderCart` (`src/OrderCart.java`) และ `Main` (`src/Main.java`)
- `OrderCart` เก็บ `ArrayList<MenuItem>` จึงรองรับ Object ของทั้ง `Beverage` และ `Bakery` ร่วมกันได้แบบ Polymorphism
- `getGrandTotal()` และ `printReceipt()` คำนวณยอดรวมผ่าน `calculatePrice()` และเรียก `displayInfo()` ของแต่ละ Subclass

## วิธีคอมไพล์และรันโปรแกรม

```bash
javac -encoding UTF-8 -d out src/MenuItem.java src/Beverage.java src/Bakery.java src/OrderCart.java src/Main.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main
```

## ภาพผลลัพธ์การรันโปรแกรม (Output)

![Program Output](assets/output.png)
