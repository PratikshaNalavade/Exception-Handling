package com.throwsex;

public class ThrowsEx {

	public static void main(String[] args) throws InterruptedException {
		for(int i=0;i<10;i++)
		{
			System.out.println("Hello I am in the loop");
			Thread.sleep(2000);
		}

	}

}
