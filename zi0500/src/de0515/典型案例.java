package de0515;
import java.util.Scanner;
public class 典型案例 {
    public static void main(String[] args) {
        //创建Scanner对象scan，接受从控制后台输入的信息
        Scanner scan = new Scanner(System.in);
        //定义奖金组prize,并赋值
        int[] prize = {9, 99, 199, 299, 399, 499, 599};
        System.out.println("本次奖金分别是：");
        //循环输出奖金金额
        for (int i = 0; i < prize.length; i++)
            System.out.println(prize[i] + "元");
        System.out.println();//换行
        System.out.println("*************");
        System.out.println("现场观众姓名 ：");
        //扫描String型数据并赋值给viewername
        String viewername = scan.nextLine();
        //将viewername型数据分割，并赋值给name
        String[] name = viewername.split("");
        System.out.println("**抽奖3个幸运观众，还可以随机获得奖金**");
        int[] numname = new int[3];//定义int型数组numname
        int numprize;//定义int型变量numprize
        for (int i = 0; i < 3; i++) {
            //随机循环3次
            //在1到name.length之间随机生成一个数
            numname[i] = (int) (Math.random() * name.length);
            //循环比较numname中的元素是否相等
            for (int k = 0; k < i; k++) {
                //如果相等
                if (numname[i] == numname[k] && i != 0) {
                    i--;//i减1，重新生成随机数
                    break;//跳出本次循环
                }
            }
        }
        for (int i = 0; i < 3; i++) {//循环3次
            //输出姓名
            System.out.println("姓名" + name[numname[i]] + "");
            numprize = (int) (Math.random() * prize.length);
            //输出奖金
            System.out.println("奖金" + prize[numprize] + "元");
        }
        scan.close();//关闭scan
    }
}
