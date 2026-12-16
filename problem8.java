import java.util.*;
class problem8{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number:");
        int a=in.nextInt();
        if(a>=10 && a<=50)
        {
            System.out.println("Number is between 10 and 50");
        }
        else 
        {
            System.out.println("Enter the number between 10 and 50");
        }
    }
}