package com.throwex;

public class ThrowEx {

	public static void main(String[] args) {
		int age=10;
		if(age<18)
		{
			throw new ArithmeticException("The age is not less than 18");
		}
		else
		{
			System.out.println("Welcome for driving license");
		}

	}

}
