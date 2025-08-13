package de0522;

public class Demo01 {
    public static void main(String[] args) {
        int[] a = new int[10];

        for (int i = 0; i < 10; i++) {

            a[i] = (int) (Math.random() * 88);

            System.out.print(a[i] + "\t");
        }

        //将第三个元素修改成90
        a[2] = 90;
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + "\t");
        }
        System.out.println();

        //删除第四个元素
        for (int i = 3; i < a.length - 1; i++) {
            a[i] = a[i + 1];
        }
        for (int i = 0; i < a.length - 1; i++) {
            System.out.print(a[i] + "\t");
        }

        //在第五个元素处添加元素999
        System.out.println();
        int index = 4, value = 999;
        int[] j = new int[a.length + 1];
        for (int b = 0; b < index; b++) {
            j[b] = a[b];
        }
        j[index] = value;
        for (int b = index; b < a.length; b++) {
            j[b + 1] = a[b];
        }
        for (int i = 0; i < j.length; i++) {
            System.out.print(j[i] + "\t");
        }
        System.out.println();
    }
}