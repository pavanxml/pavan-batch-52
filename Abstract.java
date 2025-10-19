package com.abstract_class.www;
abstract class A
{
	public abstract void m1();
	public void m2(){
		System.out.println("Method-M2");
	}
}

class B extends A
{
	@Override
	public void m1(){
		System.out.println("Method-M1");
	}
}
public class Abstract
{
	public static void main(String[]args)
	{
	B b=new B();
	System.out.println("hii");
	b.m1();
	b.m2();
	}
}