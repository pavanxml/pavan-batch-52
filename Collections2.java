import java.util.*;
class Collections2
{
	public static void main(String[] args) 
	{
     ArrayList<String> l1=new ArrayList<String>();
	 l1.add("one");
	 l1.add("two");
	 l1.add("five");
	 System.out.println(l1);
	 /*l1.add("one");
	 //System.out.println(l1);
	 //l1.add(100);
	  System.out.println(l1);
	  l1.add(null);
	   System.out.println(l1);*/
	   
	   
	  /* System.out.println(l1.isEmpty());
	   System.out.println(l1.contains("one"));
	   for(int i=0;i<l1.size();i++){
		System.out.println(l1.get(i));
	   }*/
	   l1.remove("five");
	   System.out.println(l1);
	
	   l1.clear();
	   System.out.println(l1);\
	}
}
