import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;
class DateOfBirth 
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the DOB in yyyy-mm-dd: ");
		String dob=sc.next();
		LocalDate date1=LocalDate.parse(dob);
		LocalDate date2=LocalDate.now();
		Period p= Period.between(date1, date2);
		int year=p.getYears();
		System.out.println("your age is: "+year);
	}
}
