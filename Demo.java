package com.exceptionhandlingex;

public class Demo {
	
	public static void main(String args[])
	{
		System.out.println("The program is started");
		int a=20;
		int b=0;
		int ans=0;
		
		try { //it includes the code which feel throws an error
			ans=a/b;
		}
		catch(Exception e) //it includes the code to handle errors
		{
			System.out.println(e);
		}
		
		System.out.println("The output is:"+ans);
		System.out.println("The program is over");
	}
			

}
