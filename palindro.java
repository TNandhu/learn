import java.util.Scanner;
class palindro{
    public static void main(String[ ]args)
{
    Scanner num=new Scanner(System.in);
    int n=num.nextInt();
    int o=n;
    int r=0;
    while(n !=0){
        int d=n%10;
        r=r*10+d;
        n=n/10;
    }
    if(r==o){
        System.out.println(o+" is a palindrome");
    }
    else{
        System.out.println(o+" is not a palindrome");
    }
}
}