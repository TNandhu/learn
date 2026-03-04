public class fibno{
    public static void main(String[] args){
        int num=0;
        int first=0;
        int second=1;
        for(int i=0; i<=10; i++){
            System.out.print(num+" ");
            first=second;
            second=num;
            num=first+second;
        }
    }
}
