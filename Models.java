package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Models {

    private Models() {}

    // EQUIPMENT CLASS
    public static class Equipment implements Serializable {

        private static final long serialVersionUID = 1L;

        private String id;
        private String name;
        private String category;
        private String condition;

        private int quantity;
        private int available;

        public Equipment(String id, String name, String category,
                         int quantity, String condition) {

            this.id = id;
            this.name = name;
            this.category = category;
            this.quantity = quantity;
            this.available = quantity;
            this.condition = condition;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public int getQuantity() {
            return quantity;
        }

        public int getAvailable() {
            return available;
        }

        public String getCondition() {
            return condition;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public void setQuantity(int quantity) {

            int borrowed = this.quantity - this.available;

            this.quantity = quantity;
            this.available = Math.max(0, quantity - borrowed);
        }

        public void setCondition(String condition) {
            this.condition = condition;
        }

        public void borrow(int quantity) {

            if (quantity < 1 || quantity > available) {
                throw new IllegalArgumentException(
                    "Not enough available equipment."
                );
            }

            available -= quantity;
        }

        public void giveBack(int quantity) {

            available = Math.min(
                this.quantity,
                available + quantity
            );
        }

        @Override
        public String toString() {

            return id + " - " + name
                + " (Available: " + available + ")";
        }
    }

    // ABSTRACT PERSON CLASS
    public static abstract class Person implements Serializable {

        private static final long serialVersionUID = 1L;

        private String id;
        private String name;
        private String department;

        public Person(String id, String name, String department) {

            this.id = id;
            this.name = name;
            this.department = department;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public abstract String getPersonType();

        public abstract int getBorrowingLimit();

        @Override
        public String toString() {

            return name + " (" + getPersonType() + ")";
        }
    }

    // STUDENT CLASS
    public static class Student extends Person {

        private static final long serialVersionUID = 1L;

        public Student(String id, String name, String department) {

            super(id, name, department);
        }

        @Override
        public String getPersonType() {
            return "Student";
        }

        @Override
        public int getBorrowingLimit() {
            return 2;
        }
    }

    // FACULTY CLASS
    public static class Faculty extends Person {

        private static final long serialVersionUID = 1L;

        public Faculty(String id, String name, String department) {

            super(id, name, department);
        }

        @Override
        public String getPersonType() {
            return "Faculty";
        }

        @Override
        public int getBorrowingLimit() {
            return 5;
        }
    }

    // BORROWING TRANSACTION CLASS
    public static class BorrowTransaction implements Serializable {

        private static final long serialVersionUID = 1L;

        private String id;
        private String borrowerId;
        private String borrowerName;
        private String equipmentId;
        private String equipmentName;

        private int quantity;

        private LocalDate borrowDate;
        private LocalDate dueDate;
        private LocalDate returnedDate;

        private boolean returned;

        public BorrowTransaction(
            String id,
            Person borrower,
            Equipment equipment,
            int quantity,
            LocalDate dueDate
        ) {

            this.id = id;

            this.borrowerId = borrower.getId();
            this.borrowerName = borrower.getName();

            this.equipmentId = equipment.getId();
            this.equipmentName = equipment.getName();

            this.quantity = quantity;

            this.borrowDate = LocalDate.now();
            this.dueDate = dueDate;

            this.returned = false;
        }

        public String getId() {
            return id;
        }

        public String getBorrowerId() {
            return borrowerId;
        }

        public String getBorrowerName() {
            return borrowerName;
        }

        public String getEquipmentId() {
            return equipmentId;
        }

        public String getEquipmentName() {
            return equipmentName;
        }

        public int getQuantity() {
            return quantity;
        }

        public LocalDate getBorrowDate() {
            return borrowDate;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public LocalDate getReturnedDate() {
            return returnedDate;
        }

        public boolean isReturned() {
            return returned;
        }

        public void markReturned() {

            returned = true;
            returnedDate = LocalDate.now();
        }

        public String getStatus() {

            if (returned) {
                return "Returned";
            }

            if (LocalDate.now().isAfter(dueDate)) {
                return "Overdue";
            }

            return "Borrowed";
        }
    }
}