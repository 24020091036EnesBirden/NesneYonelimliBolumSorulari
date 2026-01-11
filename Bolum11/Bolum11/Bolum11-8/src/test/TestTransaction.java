package test;
import tr.edu.istiklal.*;
//yapay zekadan yardım alındı
public class TestTransaction {
    public static void main(String[] args) {

        Account account = new Account(1122,1000);
        Account.setAnnualInterestRate(1.5);
        account.deposit(30);
        account.withdraw(2);

        System.out.println("yıllık faiz oranı: " + Account.getAnnualInterestRate() + "%");
        System.out.println("balance " + account.getBalance());
        System.out.println("olsuturma tarihi" + account.getDateCreated());
        System.out.println("\nTransactions:");
        System.out.println("Date                      | Type     |  Amount  |  Balance | Description");
        System.out.println("--------------------------------------------------------------------------");

        for (Transaction t : account.getTransactions()) {
            System.out.println(t);
        }
    }

    }


