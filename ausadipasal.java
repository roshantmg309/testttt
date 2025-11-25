import java.util.Scanner;


public class ausadipasal
{
   public static void main(String arg[]){
       String name;
       String medicinename;
       int price;
       int dose;
       int stock;
       Scanner scan= new Scanner (System.in);
       System.out.println("please enter your name:");
       name=scan.next();
       System.out.println("please enter your prisciped medicine");
       medicinename=scan.next();
       System.out.println("enter your medicine price");
       price=scan.nextInt();
       System.out.println("enter your desired medicine");
       dose=scan.nextInt();
       
       if(dose<500){
           System.out.println("sorry this medicine cannot be pescibe");
       }
       else{
           System.out.println("The presciption is ready");
           System.out.println("full name"+name);
           System.out.println("medicine name"+medicinename);
           System.out.println("medicine peice"+price);
           System.out.println("your dose"+dose);
       }
   }
}