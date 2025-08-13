package de0508;

public class Demo03 {
    public static void main(String[] args) {
        int[][] a = new int[10][10];
        int i = 0;
        do {
            int j = 0;
            do {
                a[i][j] = (int) (Math.random() * 55);
                System.out.print(a[i][j] + "\t");
                j++;
            } while (j < 10);
            System.out.println();
            i++;
        } while (i < 10); 
    }
}
