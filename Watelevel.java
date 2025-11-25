
public class Watelevel
{
   public static void main(String arg[]){
       int waterlevel=1000;
       System.out.println("The waterlevel is:"+waterlevel);
       //ternary
       String message=(waterlevel >= 1000)
       ? "WARNING !!! The water level is raising" 
       : "status: Normal";
       System.out.println("message");
   }
}