import java.util.*;
class problem6{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        int age=in.nextInt();
        if(age>=18)
        {
            System.out.println("Eligible for voting");
        }
        else
        {
            System.out.println("Not eligible for voting");
        }
    }
}