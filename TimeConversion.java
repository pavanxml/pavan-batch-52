import java.util.Scanner;
class TimeConversion
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the hours:");
		int hours=sc.nextInt();
		System.out.println("enter the minutes:");
		int minutes=sc.nextInt();
		System.out.println("enter the seconds");
		int seconds=sc.nextInt();
		int time=(hours*3600)+(minutes*60)+seconds;
		System.out.println("the toal seconds is:"+time);
		System.out.println("enter the total seconds:");
		int totalseconds=sc.nextInt();
		int hours1=totalseconds/3600;
		int minutes1=totalseconds%3600/60;
		int seconds1=totalseconds%60;
		System.out.println("hours"+hours1+" :minutes"+minutes+" :secomds"+seconds);
			
		
			
		
	}
}
