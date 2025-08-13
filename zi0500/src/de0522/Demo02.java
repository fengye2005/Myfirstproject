package de0522;

public class Demo02 {
    public static void main(String[] args) {
        int[][] a = new int[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                a[i][j] = (int) (Math.random() * 99);

                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
