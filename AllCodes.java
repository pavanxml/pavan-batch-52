import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;
class AllCodes
{
	int i=10;
	static int j=20;
	public void rectange()
	{
		//AllCodes a=new AllCodes();
		int k=i+j;
		System.out.println(k);
	}
	public static void square(){
		AllCodes a=new AllCodes();
		int n=a.i*a.i;
		System.out.println(n);
	}

	public static void main(String[] args) 
	{
		AllCodes a=new AllCodes();
		a.rectange();
		square();
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value:");
		int i=sc.nextInt();
		int j=(int)Math.pow(i,3);
		int k=(int)(2*Math.PI*i*i);
		System.out.println("the area of circle is :"+k);
		System.out.println(j);
		System.out.println("enter the dob od yyyy-mm-dd:");
		String dob=sc.next();
		LocalDate date1=LocalDate.parse(dob);
		LocalDate date2=LocalDate.now();
		Period p=Period.between(date1,date2);
		int age=p.getYears();
		System.out.println(age);
		
	}
}
