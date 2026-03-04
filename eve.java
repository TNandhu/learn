import java.util.Scanner;
class eve{
public static void eve()
{
    Scanner num=new Scanner(System.in);
    System.out.println("enter a:");
    int a=num.nextInt();
    System.out.println("enter b:");
    int b=num.nextInt();
    if(a%2==0)
        System.out.println("even");
    else
    {
        System.out.println("odd");
    }
}}