import java.util.Scanner;
class  Circle
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the radius of circle");
		int r=sc.nextInt();
		int area=(int)Math.PI*r*r;
		System.out.println("the area of circle:"+area);
	}
}
