import java.util.*;
class main{
    public static void main(String [] args)
    {
        System.out.println("Hi!!");
        try
        {
            int a = 10/0;
            System.out.println("Hello");
        }
        catch(Exception e){
            System.out.println("Welcome");

        }
        finally{
            System.out.println("BYE");
        }
    }
}