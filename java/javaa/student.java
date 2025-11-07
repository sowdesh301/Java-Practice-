import java.util.*;
class main
{
public static void main(String [] args)
{
Scanner sc = new Scanner (System.in);
System.out.println("Student Grade System!!");
System.out.println("Enter the number of subjects.....");
int len = sc.nextInt();
int total=0;
for(int i=1; i<=len; i++)
{

System.out.println("Enter the  "+ i+  "  subject mark");
int mark = sc.nextInt();
total+=mark;


}
System.out.println("-----Results-----");
System.out.println("Total marks of the student  "+ total);
int percentage = total/len;
System.out.println("Percentage is "+ percentage );

if(percentage>90)
{
System.out.println("Grade A");
}
else if(percentage>=80 && percentage<=90)
{
System.out.println("Grade B");
}
else if(percentage>=70 && percentage<=80)
{
System.out.println("Grade C");
}
else if(percentage>=60 && percentage<=70)
{
System.out.println("Grade D");
}
else if(percentage>=50 && percentage<=60)
{
System.out.println("Grade E");
}
else 
{
System.out.println("Fail");
}


}
}