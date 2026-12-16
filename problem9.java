import java.util.*;
class problem9{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number:");
        int a=in.nextInt();
        if(a%3==0 && a%5==0)
        {
            System.out.println("Divisiblke by both 3 and 5");
        }
        else 
        {
            System.out.println("Not divisible by 3 and 5");
        }
    }
}