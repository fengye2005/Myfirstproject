package de0508;

public class Demo01 {
    public static void main(String[] args) {
    int[][] a=new int[10][10];// 定义一个10x10的二维整型数组a
    int i=0;
    while(i<10){
        int j=0;
        while(j<10){
            a[i][j]=(int)(Math. random()*30);//数组赋值
            System.out.print(a[i][j]+"\t");//输出数组元素值
            j++;
        }
            System.out.println();//换行
            i++;
        }
    }
}