package test;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class LargestRowsAndColumns {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Dizinin boyutunu giriniz n: ");
        int n = input.nextInt();


        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = rand.nextInt(2);
            }
        }

        System.out.println("random olarak diziye eleman");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }


        ArrayList<Integer> largestRows = new ArrayList<>();
        int maxRowCount = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) count++;
            }
            if (count > maxRowCount) {
                maxRowCount = count;
                largestRows.clear();
                largestRows.add(i);
            } else if (count == maxRowCount) {
                largestRows.add(i);
            }
        }

        ArrayList<Integer> largestCols = new ArrayList<>();
        int maxColCount = 0;

        for (int j = 0; j < n; j++) {
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (matrix[i][j] == 1) count++;
            }
            if (count > maxColCount) {
                maxColCount = count;
                largestCols.clear();
                largestCols.add(j);
            } else if (count == maxColCount) {
                largestCols.add(j);
            }
        }

        System.out.println("enbuyuk satırın olduğu index " + largestRows);
        System.out.println("en buyuk sutunun olduğu index: " + largestCols);

    }
}
