package test;
import tr.edu.istiklal.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class TestCircLoan {
    public static void main(String[] args) {
        ArrayList<Object>list=new ArrayList<>();

        list.add("merhaba");
        list.add(new Loan(10000, 4.5,new Date() ));
        list.add(new Circle(5));

        for (Object obj : list){
            System.out.println(obj.toString());
        }









    }
}