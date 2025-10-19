import java.util.Scanner;
class Vamsi
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the String:");
		String a=sc.nextLine();
		System.out.println(a);
		System.out.println("enter the value of i:");
		int i=sc.nextInt();
		System.out.println("enter the value of j:");
		int j=sc.nextInt();
		int k=i+j;
		int m=k/2;
		System.out.println("the avarage of the sum is:"+m);
		if(m%2==0){
			System.out.println("even number"+m);
		}
		else{
			System.out.println("odd number"+m);
		}
		
		
	}
}
