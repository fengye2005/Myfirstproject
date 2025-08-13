package de0522;

public class Demo0001 {
    public static void main(String[] args) {
        int[] ints = new int[10];
        for (int i = 0; i < ints.length; i++) {
            ints[i] = (int) (Math.random() * 32);
        }
        System.out.print("");
        for (int intValue : ints) {
            System.out.print(intValue + " ");
        }
        System.out.println();

        //将第三个元素修改成90
        ints[2] = 90;
        for (int intValue : ints) {
            System.out.print(intValue + " ");
        }
        System.out.println();

        //删除第四个元素
        int[] I= new int[ints.length - 1];
        for (int i = 0, j = 0; i < ints.length; i++) {
            if (i != 3) {
                I[j++] = ints[i];
            }
        }
        System.out.print("");
        for (int intValue : I) {
            System.out.print(intValue + " ");
        }
        System.out.println();

        //在第五个元素后面添加元素999
        int[] A = new int[ints.length + 1];
        for (int i = 0; i < ints.length; i++) {
            if (i < 4) {
                A[i] = ints[i];
            } else {
                A[i + 1] = ints[i];
            }
        }
        A[4] = 999;
        System.out.print("");
        for (int value : A) {
            System.out.print(value + " ");
        }

    }
}

