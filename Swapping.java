import java.util.Scanner;
class  Swapping
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value of a:");
		int a=sc.nextInt();
		System.out.println("enter the value of b:");
		int b=sc.nextInt();
		System.out.println("before sawpping of a:"+a+" and b is:"+b);
		int temp=a;
		     a=b;
		     b=temp;
		System.out.println("enter the d value:");
		int d=sc.nextInt();
		System.out.println("enter the e value:");
		int e=sc.nextInt();
		System.out.println("before sawpping of d:"+d+" and e is:"+e);
	     d=d+e;
		 e=d-e;
		 d=d-e;
		 System.out.println("after swapping of a: "+a+"and b is: "+b+"and d is: "+d+"and e is: "+e);
	}
}
		
