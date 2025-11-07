import java.util.Scanner;
class main {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner (System.in);
        int m1 = sc.nextInt ();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();
        int m6 = sc.nextInt();
        double total = m1+m2+m2+m3+m4+m5+m6;
        double avg = total/6;
        String Display = "";

        if(m1>40)
        {
            if(m1>m2 && m1>m3 && m1>m4 && m1>m5 && m1>m6)
            Display = "m1 is Max" +m1;
        }
        else if(m2>40)
        {
             if(m2>m3 && m2>m4 && m2>m5 && m2>m6 )
            Display = "m3 is max" +m2;
        }
        else if(m3>40)
        {
             if(m3>m4 && m3>m5 && m3>m6)
            Display = "m4 is max" + m3;
        }
        else if(m4>40)
        {
             if(m4>m5 && m4>m6 )
            Display = "m4 is max" + m4;
        }
        else if (m5>40)
        {  
            if(m5>m6)
            Display = "m5 is max" + m5;


        }
        else if(m6>40)
        {
            if(m6>m5)
            Display = "m6 is max"+m6;
        }
        else 
        {
            System.out.println("Better luck  next time !");
        }
       
    System.out.println(Display);
    System.out.println("total is "+(int)total);
    System.out.println("Avg"+(int)avg);
        
    }


  

}
