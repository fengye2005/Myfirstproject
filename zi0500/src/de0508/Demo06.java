package de0508;

public class Demo06 {
    public static void main(String[] args) {
        int[] a = new int[10];

        for (int i = 0; i < 10; i++) {

                a[i] = (int) (Math.random() * 99);

                System.out.print(a[i]+ "\t");
            }
            System.out.println();
        }
    }

