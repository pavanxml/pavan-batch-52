import java.util.Scanner;
class Triangle 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the breadth of a trainagle:");
		int b=sc.nextInt();
		System.out.println("enter the height ofa triangle");
		int h=sc.nextInt();
		double area=0.5*b*h;
		System.out.println("Area of a Traingle:"+area);		
		
	}
}
