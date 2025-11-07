package com.java;
import java.util.*;

public class Palindrom {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the Word :");
	String st=sc.nextLine();
	String reverse="";
	for(int i=st.length()-1;i>=0;i--) {
		reverse +=st.charAt(i);
	}
	if(st.equals(reverse)) {
		System.out.println("Palindrom");
	}
	else {
		System.out.println("Not a Palindrom");
	}

	

}
}
