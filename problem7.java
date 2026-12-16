import java.util.*;
class problem7{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the first number:");
        int a=in.nextInt();
        System.out.println("Enter the second number:");
        int b=in.nextInt();
        if(a>b)
        {
            System.out.println("a is greater");
        }
        else if(a<b)
        {
            System.out.println("b is greater");
        }
        else
        {
            System.out.println("Both are equals");
        }
    }
}