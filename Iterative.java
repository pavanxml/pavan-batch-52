import java.util.Scanner;
class Iterative
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value :");
	     int n=sc.nextInt();
		 System.out.println("Enter the condition how many numbers you have to print");
		 int p=sc.nextInt();
		 int fact=1;
		 int sum=0;
	/*do
		{
		  sum+=n;
			System.out.println(n+" ");
			n++;
		}while(n<=p);
		System.out.println(sum);*/
		
		//factorial of a given number
		
		do{
			fact*=n;
			
				n--;
		
	}while(n>=p);
	System.out.println(fact);
	
	// multiplication table of given number.
	
	/*do{
				
				
		System.out.println(n+"*"+fact+"="+fact*n);
		fact++;
	}while(fact<=p);*/
	
	
	// while using only numbersQ) Write a java program to display 10 natural numbers?
	/*while(n<=p){
		System.out.println(n+"");
		n++;
	}*/
	//Q) Write a java program to find out factorial of a given number?
	/*while (n>=p)
	{
		fact*=n;
		n--;
	}
	System.out.println(fact);*/
	
	// Q) Write a java program to find out multiplication table of a given number?
	/*while(fact<=p){
		System.out.println(n+"*"+fact+"="+n*fact);
		fact++;
	}*/
	
	// Q) Write a java program to find out sum of digits of a given number?
       /* int sum=0, rem;
	while(n>0){
		
		rem=n%10;
		 sum=sum+rem;
		n=n/10;
	
	}
	System.out.println(sum);*/
	
	//Q) Write a java program to check given number is Armstrong or not?
  //153 (1*1*1+5*5*5+3*3*3)(1+125+27)(153) formula
		/*int sum=0, rem;
		int temp=n;
		while(n>0){
			rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
		if(temp==sum){
			
		System.out.println(sum+" it is an amstrong number");
		}
		else{
		System.out.println(sum+" it is not a amstrong number");
		}*/
	//Q) Write a java program to find out reverse of a given number?
	/*int rev=0, rem;
	while(n>0){
		rem=n%10;
		rev=rev*10+rem;
		n=n/10;
	}System.out.println(rev);*/

	//Q) Write a java program to check given number is palindrome or not?
	
	/*int rev=0, rem;
	int temp=n;
	while(n>0){
		rem=n%10;
		rev=rev*10+rem;
		n=n/10;
	}
	if(rev==temp){
		System.out.println(rev+" it is an palindrome");
	}
	else{
		System.out.println(rev+" it is not an palindrome");
	}*/
		
/*Q) One day a frog fell down in a well of 10 meters. Each day frog tries to come 
out from the well so Frog jumps 2 meters and rollback 1 meter. Write a java program 
to calculate in how many days a frog will come out from the well.*/
/* int wellLength=10;
 int jumpLength=2;
 int rollback=1;
 int currentposition=0;
	 int days=0;
 while(currentposition<=wellLength){
	currentposition+=jumpLength;
	if(currentposition>wellLength)
		break;
	
		currentposition-=rollback;
		days++;

 }
 System.out.println("In "+days+" frog will come out from the well");*/
 
 /*Q) Write a java program to display reverse of a given number?

input:
	123

output:
	ThreeTwoOne */
	
	while(n>0){
	int digit=n%10;
	
	switch(digit){
		case 0:System.out.println("Zero");break;
		case 1:System.out.println("One"); break;
		case 2:System.out.println("Two");break;
		case 3:System.out.println("Three");break;
		case 4:System.out.println("Four");break;
		case 5:System.out.println("Five");break;
		case 6:System.out.println("Six");break;
		case 7:System.out.println("Seven");break;
		case 8:System.out.println("Eight");break;
		case 9:System.out.println("Nine");break;
		default: System.out.println("invalid number");
		
	}n/=10;
	}
 
}
}                    
