
package test;
import tr.edu.istiklal.MaxInArrayList;
import java.util.Scanner;
import java.util.ArrayList;

import static tr.edu.istiklal.MaxInArrayList.max;

public class TestMaxArrayList{
public static void main(String[] args) {

    ArrayList<Integer> array = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    System.out.println("0 ile biten bir sayı dizisi giriniz");
    while (true) {
        int sayi = input.nextInt();
        if (sayi == 0) {
            break;
        }
        array.add(sayi);
    }
    Integer enb=max(array);
    if(enb!=null){
        System.out.println("Dizideki enbuyuk elemanı : "+enb);
    }

    input.close();



}
}