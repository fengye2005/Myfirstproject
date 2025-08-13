package de0508;

public class Demo07 {
    public static void main(String[] args) {
        int[] a = new int[10];
        int i = 0;
        do {
                a[i] = (int) (Math.random() * 55);
                System.out.print(a[i] + "\t");
            System.out.println();
            i++;
        } while (i < 10);
    }
}
