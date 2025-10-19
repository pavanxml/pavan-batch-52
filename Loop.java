import java.util.Scanner;
class Loops
{
	public static void main(String[] args) 
	{
	Scanner sc= new Scanner(System.in);
	//Q) Write a java program to check given number is prime or not?
		int n=sc.nextInt();
		boolean flag=true;
		for(int i=2;i>=n;i++)
		{
			if(n%i==0){
				flag=false;
				break;
			}
		}
		if(flag=true){
			System.out.println("it is a prime number");
		}
			else{
				System.out.println("It is not a prime number");
			}
	
	}
}
