/*// Java Program to print
// Pyramid pattern
import java.util.*;

class Geeks {
    
    // Function to demonstrate pattern
    public static void printPattern(int n)
    {
        int i, j;

        // outer loop to handle rows
        for (i = 1; i <= n; i++) {

            // inner loop to handle columns
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // printing new line for each row
            System.out.println();
        }
    }

    // Driver Function
    public static void main(String args[])
    {
        int n = 6;
        printPattern(n);
    }

}
*/
import java.util.*;
class main
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        String reverse ="";
        for(int i=s.length()-1; i>=0; i--)
        {
            reverse+=s.charAt(i);
        }
        System.out.println(reverse);
        if(s==reverse)
        {
            System.out.println("palindrome");

        }
        else{
            System.out.println("not palidrome");
        }
    }
}