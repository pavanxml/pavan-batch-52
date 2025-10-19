import java.util.Scanner;
class Perimeter 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the radius of the circle:");
		int r=sc.nextInt();
		double perimeter=2*Math.PI*r;
		System.out.printf("the perimeter of the circle is:%.2f",perimeter);
	}
}
