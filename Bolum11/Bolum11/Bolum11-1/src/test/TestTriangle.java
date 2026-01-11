package test;

import tr.edu.istiklal.Triangle;


import java.util.Scanner;

public class TestTriangle {
    public static void main(String[] args) {

        Scanner input =new Scanner(System.in);
        System.out.println("Üçgenin birinci kenarını giriniz");
        double side1=input.nextDouble();
        System.out.println("Üçgenin ikinci kenarını giriniz");
        double side2=input.nextDouble();
        System.out.println("Üçgenin üçüncükenarını giriniz");
        double side3=input.nextDouble();
        System.out.println("Üçgenin rengini giriniz");
        String renk=input.next();
        System.out.println("Üçgen dolumu onu giriniz");
        boolean doluluk= input.nextBoolean();

        Triangle triangle=new Triangle(side1,side2,side3);
        triangle.setRenk(renk);
        triangle.setDoluluk(doluluk);

        System.out.println("\n"+triangle.toString());
        System.out.println("Üçgenin alanı:"+triangle.getArea());
        System.out.println("Üçgenin çevresi:"+triangle.getPerimeter());
        System.out.println("Üçgenin rengi:"+triangle.getRenk());
        System.out.println("Üçgen dolumu:"+triangle.getDoluluk());








    }
}