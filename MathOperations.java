import java.util.*;

public class MathOperations
{
    public static void main(String arg[]){
     //Arthmatic operation
     Scanner input=new Scanner(System.in);
     System.out.println("Enter your Grade:");
     int grade= input.nextInt();
     String a=(grade >=40)?"pass": "fail";
     System.out.println(a);
    }
}