package OPPS.String.Test3;

import java.util.Scanner;

public class FirstQ {

    public static void findMinMax(int[] num) {

        if (num == null || num.length == 0) {
            System.out.println("Array empty no value");
            return;
        }

        int min = num[0];
        int max = num[0];

        for (int i = 1; i < num.length; i++) {
            if (num[i] < min) {
                min = num[i];
            }
            if (num[i] > max) {
                max = num[i];
            }
        }

        System.out.println("Minimun Value : " + min );
        System.out.println("Maximum Value : " + max );
    }

    public static void main(String[] args) {

      Scanner sc=new Scanner(System.in);
      int length=sc.nextInt();
      int[] arr= new int[length];
        for (int i = 0; i < length; i++) {
            arr[i]=sc.nextInt();
        }

        findMinMax(arr);
    }
}

