# FizzBuzz TDD Project (Java & JUnit)

โปรเจกต์นี้พัฒนาโปรแกรม **FizzBuzz** ด้วยภาษา Java โดยใช้กระบวนการพัฒนาแบบ **Test-Driven Development (TDD)** ร่วมกับ **JUnit 5** สำหรับการทำ Unit Testing

---

## รายละเอียดและเงื่อนไขของโปรแกรม
โปรแกรมจะทำการแสดงผลตัวเลขจำนวนเต็มตั้งแต่ **1 ถึง 100** โดยมีเงื่อนไขดังนี้:
1. หากตัวเลขนั้นเป็น **ผลคูณของ 3** (หารด้วย 3 ลงตัว) จะแสดงผลคำว่า **`Fizz`** แทนตัวเลขนั้น
2. หากตัวเลขนั้นเป็น **ผลคูณของ 5** (หารด้วย 5 ลงตัว) จะแสดงผลคำว่า **`Buzz`** แทนตัวเลขนั้น
3. หากตัวเลขนั้นเป็น **ผลคูณของทั้ง 3 และ 5** (หารด้วย 15 ลงตัว) จะแสดงผลคำว่า **`FizzBuzz`** แทนตัวเลขนั้น
4. หากไม่ตรงกับเงื่อนไขข้างต้น จะแสดงผลตัวเลขนั้นตามปกติ

---

## โครงสร้างของ Repository
```text
├── AboutMyTeam/
│   └── TeamWorkflow.md      # ข้อมูลสมาชิกในทีมและกระบวนการทำงานร่วมกัน
├── Project/                 # โฟลเดอร์เก็บ Source Code และ Unit Tests ของโปรเจกต์
│   ├── src/main/java/       # โค้ดหลักของโปรแกรม (FizzBuzz.java)
│   └── src/test/java/       # โค้ดทดสอบ Unit Test (FizzBuzzTest.java)
└── README.md                # คำอธิบายรายละเอียดของโครงการ
```

---

## เทคโนโลยีและเครื่องมือที่ใช้
* **ภาษาโปรแกรม:** Java (JDK 17+)
* **Testing Framework:** JUnit 5
* **กระบวนการพัฒนา:** Test-Driven Development (Red → Green → Refactor)
* **Version Control:** Git / GitHub

---

## วิธีการรันโปรแกรมและทดสอบ (How to Run & Test)

### 1. การรัน Unit Test (JUnit)
สามารถรันผ่าน IDE (เช่น IntelliJ IDEA, Eclipse, VS Code) โดยคลิกขวาที่ไฟล์ `FizzBuzzTest.java` แล้วเลือก **Run 'FizzBuzzTest'** หรือใช้คำสั่งผ่าน Terminal (กรณีใช้ Maven):
```bash
mvn test
```

### 2. การรันโปรแกรมหลัก
คอมไพล์และรันคลาส `FizzBuzz` เพื่อแสดงผลลัพธ์ตัวเลข 1-100:
```bash
javac FizzBuzz.java
java FizzBuzz
```

---

## 👥 ทีมผู้พัฒนา
สามารถดูรายชื่อสมาชิกและขั้นตอนการทำงานร่วมกันของทีมได้ที่ไฟล์ [AboutMyTeam/TeamWorkflow.md](./AboutMyTeam/TeamWorkflow.md)
