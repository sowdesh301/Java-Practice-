package com.java;
class college
{
	public void role()
	{
		System.out.println("This is college");
	}
	
}
class student extends college
{
	
	public void role(int a, int b)
	{
		System.out.println("I am a student"+a+b);
		
	}

}
class professor extends student
{
	public void role()
	{
		System.out.println("I am a professor");
	}

	
}

public class over {
	public static void main (String []args)
	{
		professor professor = new professor();
		student student = new student();
		professor.role();
	    student.role(10,20);
		
	}

}
