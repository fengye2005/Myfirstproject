package de0508;

public class Demo04 {
    public static void main(String[] args) {
        int[][] a = new int[9][9];
        for (int[] row : a) {
            for (int va : row) {//定义数组类型
                va = (int) (Math.random() * 81);
                System.out.print(va + "\t");
            }
            System.out.println();
        }
    }
}
