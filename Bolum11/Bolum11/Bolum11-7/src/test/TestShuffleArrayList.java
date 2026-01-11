package test;

import java.util.ArrayList;
import java.util.Collections;

public class TestShuffleArrayList {

    public static void shuffle(ArrayList<Integer> list) {
            Collections.shuffle(list);
    }

    public static void main(String[] args) {

        ArrayList<Integer> sayilar = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            sayilar.add(i);
        }

        System.out.println("Karıştırmadan önce: " + sayilar);
        shuffle(sayilar);
        System.out.println("Karıştırmadan sonra: " + sayilar);
    }
}
