package com.abstract_class.www;
abstract class Animal 
{
public abstract void sound();
}
class Dog extends Animal
{
	@Override
	public void sound(){
		System.out.println("Bow-Bow");
	}
	
}

public class Abstraction
{
	public static void main(String[] args){
	Dog d= new Dog();
	d.sound();
	
	}
	
}