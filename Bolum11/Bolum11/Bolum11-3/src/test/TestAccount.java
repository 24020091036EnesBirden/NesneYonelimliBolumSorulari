package test;

import tr.edu.istiklal.Account;
import tr.edu.istiklal.CheckingAccount;
import tr.edu.istiklal.SavingsAccount;

public class TestAccount {
    public static void main(String[] args) {

        Account  account = new Account(1023,50000);
        account.setAnnualInterestRate(4.5);

        SavingsAccount savingsAccount =new SavingsAccount(1024,60000);
        savingsAccount.setAnnualInterestRate(4.5);

        CheckingAccount checkingAccount=new CheckingAccount(1025,70000, 500);
        checkingAccount.setAnnualInterestRate(4.5);
        savingsAccount.withdraw(40000);
        checkingAccount.withdraw(80000);
        System.out.println("hesap bilgileri");
        System.out.println(account);
        System.out.println("-----------------");
        System.out.println(savingsAccount);
        System.out.println("-----------------");
        System.out.println(checkingAccount);
        System.out.println("-----------------");



    }
}