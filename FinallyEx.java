package com.finallyex;

public class FinallyEx {

	public static void main(String[] args) {
		int a=20;
		int b=0;
		int ans=0;
		
		try {
			ans=a/b;
			
		}
		
//		catch(Exception e)
//		{
//			System.out.println("This is catch block");
//		}
		
		finally {  //clean up code , used to close file or connection
			System.out.println("This is finally block");
		}
		
		
		System.out.println(ans);
		System.out.println("Program is over");
		

	}

}
