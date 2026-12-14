package Arrays;

import java.util.Scanner;

public class Arrayss {

    Scanner Scanner = new Scanner(System.in);
    public void traversal(int[] a) {
        System.out.println("the elements are: ");
        for (int i = 0; i < a.length; i++) {
            System.out.println("index[" + i + "]=" + a[i]);

        }
    }

    public void traversal2(int[] a) {
        System.out.println("the elements are: ");
        for (int e : a) {
            System.out.println(e);

        }
    }

    public void r_traversal(int[] a) {
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.println("index[" + i + "]=" + a[i]);
        }

    }

    public void input(int[] a ){
        System.out.println("enter numbers: "  +a.length+" numbers");

        for (int i = 0; i < a.length; i++) {
            a[i]= Scanner.nextInt();

        System.out.println("index[" + i + "]=" + a[i]);}
    }




}