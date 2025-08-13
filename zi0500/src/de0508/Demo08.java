package de0508;

public class Demo08 {
    public static void main(String[] args) {
        int[] ints = new int[10];
        for (int intValue : ints) {
            intValue = (int) (Math.random() * 3223);
            System.out.println(intValue);
        }
    }
}