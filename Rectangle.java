import java.util.Scanner;
class Rectangle 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the length of rectange");
		int l=sc.nextInt();
		System.out.println("enter the breadth of recatangle");
		int b=sc.nextInt();
		int area=l*b;
		System.out.println("the area of rextangle is:"+area);
		
		}
}
