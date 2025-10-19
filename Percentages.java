import java.util.Scanner;
class Percentages
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value:");
		int n=sc.nextInt();
		System.out.println("enther the how munch percentage you want ,please enter: ");
		int per=sc.nextInt();
		double tds=(double)n*per/100;//n% of given value
		System.out.println("the  percentage of the number is:"+tds);
	}
}
