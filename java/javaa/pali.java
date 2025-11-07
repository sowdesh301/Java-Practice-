import java.util.*;
//class main
/*{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        String name = sc.nextLine();
        String reverse = "";
        for(int i=name.length()-1; i>=0; i--)
        {
            reverse+=name.charAt(i);

        }
        System.out.println(reverse);
    }
}
*/
class main{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        String name = sc.nextLine();
        boolean ispali= true;
        String left = null;
        String right= null;
        for(int i=0; i<name.length()-1; i++)
        {
            left = name.substring(i,i+1);
            right=name.substring(name.length()-1-i,name.length()-i);
            if(!left.equals(right))
            {
                ispali = false;
                System.out.println("Not palindrome");
                break;


        
            }
        }
            if(ispali)
            {
                System.out.println("Palindrome");
            }


        }
    
}