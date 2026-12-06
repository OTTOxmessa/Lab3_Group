# Team Workflow & Member Information

เอกสารนี้อธิบายข้อมูลสมาชิกภายในทีม บทบาทหน้าที่ และกระบวนการทำงานร่วมกันผ่าน GitHub สำหรับพัฒนาโปรแกรม **Fizz Buzz** ด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)**

---

## 1. รายละเอียดสมาชิกภายในทีม (Team Members)

ทีมแบ่งงานตาม **เงื่อนไขของโจทย์ (Requirement-based TDD)** เพื่อให้สมาชิกทุกคนสามารถทำงานบน Branch ของตนเองได้พร้อมกัน ครบทั้งวงจร **Red → Green → Refactor** และได้ฝึกการรวมโค้ด (Merge) เข้าสู่ `main` ร่วมกัน

| ลำดับ | ชื่อ - นามสกุล | รหัสนักศึกษา | GitHub Username | ชื่อ Branch | หน้าที่หลัก (TDD & Repository) |
| :---: | :--- | :---: | :--- | :--- | :--- |
| 1 | รัฐภูมิ แฝงฤทธิ์หลง | 653380373-7 | [@OTTOxmessa](https://github.com/OTTOxmessa) | `Ratthaphum_3737` | **เงื่อนไข `Buzz` (หาร 5 ลงตัว) & แสดงผล 1–100**<br>• เขียน Test + Code + Refactor สำหรับกรณีหาร 5 ลงตัว และลูปแสดงผล 1–100<br>• สร้าง Team Repository, เพิ่ม Collaborators และดูแล `README.md` |
| 2 | ชุตินันท์ หมายสุข | 673380401-6 | [@nchuti27](https://github.com/nchuti27) | `Chutinan_4016` | **โครงสร้างเริ่มต้น & เงื่อนไข `Fizz` (หาร 3 ลงตัว)**<br>• ตั้งค่า JUnit และวางโครงสร้าง `FizzBuzz.java` / `FizzBuzzTest.java`<br>• เขียน Test + Code + Refactor สำหรับตัวเลขปกติและกรณีหาร 3 ลงตัว |
| 3 | จีรภัทร แก้วดี | 673380577-9 | [@Awmax001](https://github.com/Awmax001) | `Jiraphat_5779` | **เงื่อนไข `FizzBuzz` (หาร 3 และ 5 ลงตัว) & Final Refactor**<br>• เขียน Test + Code + Refactor สำหรับกรณีหารทั้ง 3 และ 5 ลงตัว<br>• ตรวจสอบการ Merge เข้า `main`, ช่วยแก้ Conflict และ Refactor โค้ดภาพรวม |

---

## 2. แผนภาพกระบวนการทำงานร่วมกัน (Workflow Diagram)

```mermaid
flowchart TD
    A["1. สร้าง Team Repository & เพิ่ม Collaborators<br/>(รัฐภูมิ)"] --> B["2. สร้างโฟลเดอร์ AboutMyTeam และ Project<br/>เพิ่ม TeamWorkflow.md และ README.md"]
    B --> C["3. สมาชิกทุกคนสร้าง Branch ส่วนตัวจาก main"]

    C --> D1["ชุตินันท์ (Chutinan_4016)<br/>TDD: โครงคลาส + เลขปกติ + Fizz"]
    C --> D2["รัฐภูมิ (Ratthaphum_3737)<br/>TDD: Buzz + ลูปแสดงผล 1-100"]
    C --> D3["จีรภัทร (Jiraphat_5779)<br/>TDD: FizzBuzz (หาร 3 และ 5)"]

    D1 --> E["4. ทยอย Merge งานแต่ละ Branch เข้า main"]
    D2 --> E
    D3 --> E

    E --> F{"เกิด Merge Conflict?"}
    F -- "ใช่" --> G["ร่วมกันแก้ไข Conflict บนไฟล์ที่ชนกัน<br/>และรัน JUnit Test ยืนยันผล"]
    G --> H["5. Final Refactor & ทดสอบผ่าน 100%<br/>(จีรภัทร)"]
    F -- "ไม่ใช่" --> H

    H --> I["6. ทุกคน Pull main ล่าสุดเข้า Branch ตนเอง<br/>สร้าง About_Author.md แล้ว Commit & Push"]
```

---

## 3. กระบวนการทำงานร่วมกันของทีม (Collaboration Workflow)

### 3.1 การจัดการ Repository และ Branch
1. **โครงสร้างโฟลเดอร์:**
   * `AboutMyTeam/` — เก็บเอกสารข้อมูลทีมและกระบวนการทำงาน (`TeamWorkflow.md`)
   * `Project/` — เก็บ Source Code และไฟล์ทดสอบทั้งหมด (`FizzBuzz.java`, `FizzBuzzTest.java`)
2. **กติกาการใช้ Branch:**
   * สมาชิกทุกคนต้องสร้าง Branch ของตนเองตามรูปแบบ `ชื่อจริง_รหัส4ตัวท้าย` ได้แก่ `Ratthaphum_3737`, `Chutinan_4016` และ `Jiraphat_5779`
   * ห้ามแก้ไขไฟล์บน `main` branch โดยตรง ให้พัฒนาและรัน Unit Test บน Branch ของตนเองให้ผ่านก่อนเสมอ
   * ก่อนเริ่มงานและก่อน Merge เข้า `main` ทุกครั้ง ต้องอัปเดตโค้ดล่าสุดจาก `main` (`git pull origin main`) มายัง Branch ของตนเองก่อน

### 3.2 ขั้นตอนการพัฒนาแบบ TDD ร่วมกัน (Red → Green → Refactor)
1. **วางโครงสร้างเริ่มต้น:** ชุตินันท์สร้างโครงคลาส `Project/FizzBuzz.java` และไฟล์ทดสอบ `Project/FizzBuzzTest.java` พร้อมตั้งค่า JUnit แล้ว Merge เข้า `main` เพื่อให้สมาชิกทุกคนดึงไปใช้เป็นฐานเดียวกัน
2. **พัฒนาแบบคู่ขนานตามเงื่อนไข:** สมาชิกทั้ง 3 คนทำงานบน Branch ของตนเองตามรอบ TDD:
   * **Red:** เขียน JUnit Test ใน `FizzBuzzTest.java` สำหรับเงื่อนไขที่รับผิดชอบและรันให้เห็นผล **Fail** ก่อน
   * **Green:** เขียนโค้ดใน `FizzBuzz.java` ให้เงื่อนไขของตนเองผ่าน **Pass**
   * **Refactor:** ปรับชื่อตัวแปร/เมธอดให้ชัดเจนและลดโค้ดซ้ำซ้อนโดยที่ Test ยังคง **Pass**
3. **รวมโค้ดเข้าสู่ `main`:** ทยอย Merge งานจากแต่ละ Branch เข้า `main` ทีละคน พร้อมรัน JUnit Test รวมทุกกรณี (1–100) หลังการ Merge ทุกครั้ง
4. **งานรายบุคคล (ข้อ 10–11):** เมื่อโค้ดหลักบน `main` สมบูรณ์แล้ว สมาชิกทุกคนสร้างไฟล์ `About_Author.md` บน Local Repository ใน Branch ของตนเอง โดยคัดลอกข้อมูลจาก `Startfile.txt` (กิจกรรม 3.1) ตรวจสอบความถูกต้องแล้ว Commit และ Push ขึ้น Team Repository

### 3.3 ข้อตกลงการ Commit และการแก้ปัญหา Merge Conflict
* **รูปแบบ Commit Message:** เขียนให้สื่อความหมายชัดเจนว่าแก้ไขส่วนใด เช่น `Created TeamWorkflow.md`, `Add Fizz test and logic`, `Implement Buzz and 1-100 loop`, `Add FizzBuzz condition`
* **แนวทางแก้ Merge Conflict:** เนื่องจากสมาชิกทุกคนแก้ไขไฟล์ `FizzBuzz.java` และ `FizzBuzzTest.java` ร่วมกัน หากเกิด Conflict ตอน Merge เข้า `main` สมาชิกในทีมจะเปิดตรวจสอบจุดที่ขัดแย้งร่วมกัน เก็บโค้ดของทุกเงื่อนไขให้ครบถ้วน รัน JUnit Test ให้ผ่านทั้งชุดก่อนทำการ Commit และ Push ขึ้น GitHub