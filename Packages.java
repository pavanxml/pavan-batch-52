package com.abstract_class.www;
import java.util.Calendar;
class Packages
{
	public static void main(String[] args) 
	{
	Calendar c=Calendaetr.getInstance();
	int h=c.get(Calendar.HOUR_OF_DAY);
   if(h<12){
	System.out.println("Say good morning !");
   }
   else if(h<16){
	System.out.println("Say good afternoon !");
   }
   else if(h<20){
	System.out.println("Say good evening !");
   }
   else{
	System.out.println("Say good night !");
   }
	}
}
