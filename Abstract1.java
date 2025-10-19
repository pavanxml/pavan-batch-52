package com.abstract_class.www;

abstract class Plan
{
	protected double rate;
	public abstract void getrate();
	public void billAmount(int units){
		System.out.println(" total units is: "+units);
		System.out.println("Total bill amount is: "+units*rate);
	} 
	
}
class Domesticplan extends Plan
{
	@Override
	public void getrate(){
		rate=2.5;
	}
}
class Comercialplan extends Plan
{
	@Override
	public void getrate(){
		rate=5;
	}
}

public class Abstract1
{
	public static void main(String[] args)
	{
	Domesticplan dp=new Domesticplan();
	Comercialplan cp=new Comercialplan();
	dp.getrate();
	dp.billAmount(250);
	cp.getrate();
	cp.billAmount(250);
}
}
