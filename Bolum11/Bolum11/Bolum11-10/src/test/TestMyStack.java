package test;
import tr.edu.istiklal.MyStack;
import java.util.Scanner;

//yapay zekadan destek alındı
public class TestMyStack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MyStack<String> stack = new MyStack<>();

        System.out.println("5 adet strğing verisi girin");
        for (int i = 0; i < 5; i++) {
            System.out.print("String " + (i + 1) + ": ");
            stack.push(input.nextLine());
        }

        System.out.println("\nTers sıradaki hali");
        String str;
        while ((str = stack.pop()) != null) {
            System.out.println(str);
        }
    }
}