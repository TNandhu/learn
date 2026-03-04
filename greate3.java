import java.util.Scanner;
class greate3
{
    public static void main(String[]args)
     {
        Scanner num=new Scanner(System.in);
        System.out.println("Enter first number:");
        int a=num.nextInt();
        System.out.println("Enter second number:");
        int b=num.nextInt();
        System.out.println("Enter third number:");
        int c=num.nextInt();
        if(a>b && a>c)
            System.out.println(a+" is greater");
        else if(b>a && b>c)
            System.out.println(b+" is greater");
        else
            System.out.println(c+" is greater");
     }
}