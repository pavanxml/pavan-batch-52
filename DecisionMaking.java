import java.util.Scanner;
class DecisionMaking
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		//System.out.println("enter the value");
		//int n=sc.nextInt();
		
		// if statement only
		
		/*System.out.println("stmt1");
		if (n>=0)
		{
		System.out.println("stmt2");
		}
		System.out.println("stmt3");*/
		
		//using only if statement developed code even and odd 
		
		/*if (n%2==0)//only odd logic is n%2!==0 or n%2==1
		{
			System.out.println(n+"is even number");
			System.exit(0);
		}
		System.out.println(n+"is odd number");*/
		
		
		//it is for positive and negative number program using if-else
		
		/*if (n==0)
		{
			System.out.println(n+" it is not positive and negative number");
			System.exit(0);
		}
		if(n>0){
			System.out.println(n+"it is  positive number");
			System.exit(0);
		}
			System.out.println(n+"it is negative number");*/
			
			// This is the one logical question the jhon has purchased shoes or not using only if condition
			
			
			/*if(n%3==0 && n%5==0){
				System.out.println("jhon purchased shoes");
				System.exit(0);
				
			}
			System.out.println("jhon is not purchased shoes");*/
			
			//This code is for the eligibility of the vote usinf only if statement
			
			/*if(n>=18){
			System.out.println("your age is:"+n+ " so, you are is eligible for vote");
			System.exit(0);
			}
			System.out.println("your age is:"+n+ " so, you are is not eligible for vote");*/
				
				/*if(n%4==0 && n%100!=0 || n%400==0)
			{
			System.out.println("It is a leap year");
			System.exit(0);
			}
			System.out.println("It is not a leap year");*/
			
		// this using the if else condition 
		
		/*System.out.println("stmt1");
		
		if(true)
		{
			System.out.println("stmt2");
		}
		else
		{
			System.out.println("stmt3");
		}
		
		System.out.println("stmt4");*/
		
		//this is using if-else statements 
		
		/*System.out.println("Enter the age :");
		int age = sc.nextInt();
		
		if(age>=18)
			System.out.println("U r eligible to vote");
		else
			System.out.println("U r not eligible to vote");*/
		
		//greatest of two numbers 

		/*System.out.println("Enter the first number :");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number :");
		int b = sc.nextInt();
		
		if(a>b)
			System.out.println(a+" is greatest");
		else
			System.out.println(b+" is greatest");*/
			
		
		//even or odd using if-else statements
		
		/*System.out.println("Enter the number :");
		int n = sc.nextInt();
		
		if(n%2!=0)
			System.out.println("It is odd number");
		else
			System.out.println("It is not odd number");*/
		
	//positive and negative using if-else
	
	/*System.out.println("Enter the number :");
		int n = sc.nextInt();
		
		if(n==0)
		{
			System.out.println("It is not a positive or negative number");
			System.exit(0);
		}
		
		if(n>0)
			System.out.println("It is a positive number");
		else
			System.out.println("It is a negative number");*/
			
	//leap year or not using if-else
	
		System.out.println("Enter the year :");
		int year = sc.nextInt();
		
		if(year%4==0 && year%100!=0 || year%400==0)
			System.out.println("It is a leap year");
		else
			System.out.println("It is not a leap year");
			
	
//iii) if else if ladder

/*System.out.println("enter the number:");
int option=sc.nextInt();
if(option==100)2
	System.out.println("It is police number");
else if (option==108)
{
	System.out.println("it is emergency number");
}
else if (option==103)
{
	System.out.println("It is an enquiry number");
	
}
else if (option==101)
{
	System.out.println("It is fire-brigade number");
}*/
    //using else if- ladder developing the average odf the numbers
	
		/*int m1 = sc.nextInt();
		int m2 = sc.nextInt();
		int m3 = sc.nextInt();
		int m4 = sc.nextInt();
		int m5 = sc.nextInt();
		int m6 = sc.nextInt();
		
		int total = m1+m2+m3+m4+m5+m6;
		double average = (double)total/6;
		
		System.out.println("Total :"+total);
		System.out.println("Average :"+average);
		
		if(average>=70)
			System.out.println("Grade : A grade");
		else if(average>=50)
			System.out.println("Grade : B grade");
		else if(average>=35)
			System.out.println("Grade : C grade");
		else
			System.out.println("Grade : Failed");*/
	
	//nested ifusing the positive or negativenumber.
	
	/*System.out.println("Enetr the value:");
	int n=sc.nextInt();
	if(n!=0){
		if(n>0){
			System.out.println("This is the Positive number");
			System.exit(0);
		}
		System.out.println("this is the negative number");
	}
	*/
	
/*	System.out.println("Enter the weight of the items");
	int weight=sc.nextInt();
	System.out.println("Enter the shopping destination");
	String destination=sc.next().toLowerCase();
	int cost=0;
	if(destination.equals("domestic"))
		{
		if (weight <=5)
		{
			cost=500;
		}
		else
			{
				cost=500+(weight-5)*100;
			}
	else if (destination.equals("International"))
	{
		if(weight<=5)
		{
			cost=1000;
		}
		else if(Weight>5 && weight<=10)
		{
			cost=1000+(weight-5)*200;
		} 
		else{
			cost=1000+(weight-5)*200+500;
		}
	}*/
	
	//switch case:
	
		
	/*System.out.println("Enter the alphabet : ");
		char ch = sc.next().toLowerCase().charAt(0);
		
		switch(ch)
		{
			case 'a' : 
			case 'e' : 
			case 'i' : 
			case 'o' : 
			case 'u' : System.out.println("It is a vowel"); break;
			default  : System.out.println("It is a consonent");
		}*/
		
		System.out.println("Enter the option :");
		int option = sc.nextInt();
		
		switch(option)
		{
			case 100:  System.out.println("It is a police number");
					   break;
			case 103:  System.out.println("It is a enquiry number");
					   break;
			case 108:  System.out.println("It is a emergency number");
			break;
			case 101: System.out.println("fire brigade number");
			
					   break;
			default :  System.out.println("Invalid option");
		}
	
			



			
			
			
			
			
			
			
			
			
       
				
			
				
				
		
				
				
			
	}
	
}
