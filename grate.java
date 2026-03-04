import java.util.Scanner;
class grate
{
    public static void main(String[]args)
     {
        Scanner num=new Scanner(System.in);
        System.out.println("Enter first number:");
        int a=num.nextInt();
        System.out.println("Enter second number:");
        int b=num.nextInt();
        if(a>b)
            System.out.println(a+" is greater");
        else
            System.out.println(b+" is greater");
     }
}