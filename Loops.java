import java.util.Scanner;
class Loops
{
	public static void main(String[] args) 
	{
	Scanner sc= new Scanner(System.in);
	//Q) Write a java program to check given number is prime or not?
		/*System.out.println("Enter tha value");
		int n=sc.nextInt();
		boolean flag=true;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0){
				flag=false;
				break;
			}
		}
		if(flag==true){
			System.out.println("it is  a prime number");
		}
		else{
			System.out.println("It is not a prime number");
			}*/
	
	/*Q) Write a java program to display list of prime numbers from 1 to 100?

        Output:
		2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 
		43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97 */
		/*
	    for(int n=0; n<=100;n++){
		boolean flag=true;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0){
				flag=false;
				break;
			}
		}
		if(flag==true){
			System.out.print(n +" ");
		}
		
		}*/
		
		//Q) Write a java program to check given number is perfect or not?
		
		/*System.out.println("Enetr the value");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<n;i++){
			if(n%i==0){
				sum+=i;
			}
		}
			if(sum==n){
				System.out.println(n+" It is a perfect number");
			}
			else{
				System.out.println(n+" It is not a Perfect number");
			}*/
			
		//Q) Write a java program to find out GCD (Greatest Common Divisor) of two numbers?
		/*int gcd=0;
		System.out.println("Enter the fisrt number");
			int a=sc.nextInt();
		System.out.println("Enter the second number");
		    int b=sc.nextInt();
			for(int i=1;i<=a &&i<=b;i++)
		{
			if(a%i==0 && b%i==0){
				gcd=i;
			}
		}
		System.out.println(gcd);*/
		
		//Q) Write a java program to find out fibonacci series of a given number?
		System.out.println("Enetre the value which you want ");
		int n=sc.nextInt();
		int a=0; int b=1,c;
		System.out.print(a+" "+b+" ");
		for(int i=2;i<n;i++){
			
			c=a+b;
			System.out.print(c+ " ");
			a=b;
			b=c;
		}
		
		
		
	}
}
