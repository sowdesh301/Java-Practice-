import java.util.Scanner;
class fibi
    {
    public static void main (String []args)
     {
        int fn = 0;
        int sn = 1;
        int add = 0;
        for (int i=0 ;  i<20 ;i++)
        {
            add = fn+sn;
            fn=sn;
            sn=add;
            System.out.println(add);

        }
     }
    }
