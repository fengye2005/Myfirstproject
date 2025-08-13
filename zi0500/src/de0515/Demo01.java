package de0515;

public class Demo01 {
    public static void main(String[] args) {
        String str = new String();
        char[] c =new char[10];
        for (char cc : c) {
            cc = 'a';
            str += cc;
            System.out.println(str);
        }
    }
}