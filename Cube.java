import java.util.Scanner;
class Cube 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value:");
		int c=sc.nextInt();
		int cube=(int)Math.pow(c,3);
		System.out.println("the cubing of a number is:"+cube);
	}
}
