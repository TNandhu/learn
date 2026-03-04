import java.util.Scanner;
class swap2{
    public static void main(String[]args){
        Scanner num=new Scanner(System.in);
        System.out.println("enter a:");
        int a=num.nextInt();
        System.out.println("enter b:");
        int b=num.nextInt();
        int temp=a;
        a=b;
        b=temp;
        System.out.println("after swapping a="+a+" b="+b);
    }
}