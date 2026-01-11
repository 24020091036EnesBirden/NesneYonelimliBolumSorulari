package tr.edu.istiklal;

import java.util.Date;

    public class Account {
        private int id;
        private double balance;
        private double annualInterestRate;
        private Date dateCreated;

        public Account() {
            dateCreated = new Date();
        }

        public Account(int id, double balance) {
            this.id = id;
            this.balance = balance;
            this.dateCreated = new Date();
        }

        public int getId() {
            return id;
        }

        public double getBalance() {
            return balance;
        }

        public void setBalance(double balance) {
            this.balance = balance;
        }

        public double getAnnualInterestRate() {
            return annualInterestRate;
        }

        public void setAnnualInterestRate(double annualInterestRate) {
            this.annualInterestRate = annualInterestRate;
        }

        public Date getDateCreated() {
            return dateCreated;
        }

        public double getMonthlyInterestRate() {
            return annualInterestRate / 12;
        }

        public double getMonthlyInterest() {
            return balance * (getMonthlyInterestRate() / 100);
        }

        public void withdraw(double amount) {
            balance -= amount;
        }

        public void deposit(double amount) {
            balance += amount;
        }

        @Override
        public String toString() {
            return "Account ID: " + id +
                    "\nBalance: $" + balance +
                    "\nAnnual Interest Rate: " + annualInterestRate + "%" +
                    "\nDate Created: " + dateCreated;
        }


}
