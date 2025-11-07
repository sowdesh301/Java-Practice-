import java.util.*;
class main 
{
    public static void main(String [] args)
    {  
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        Add obj = new Add();
        System.out.println(obj.display(a,b));
    }  
}
class Add
{
    int display (int a, int b)
    {
        return a+b;
    }
}
