import java.util.Scanner;
class Check1
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Please enter the String");
		String str=sc.nextLine();
		System.out.println("Please enter the Integer");
		int n=sc.nextInt();
		System.out.println("Please enter the boolean value");
		boolean b=sc.nextBoolean();
		System.out.println("Please enter the Float value");
		float f=sc.nextFloat();
		System.out.println("Please enter the duoble value");
		double d= sc.nextDouble();
		System.out.println("Please enter Byte value");
		Byte c=sc.nextByte();
		System.out.println("Please enter the Short value");
		Short s=sc.nextShort();
	

		System.out.println(str+"  "+n+"  "+b+"  "+f+"  "+d+"  "+c+"  "+s);
		String rev="";
		for (int i=str.length()-1; i>=0;i-- )
		{
			rev+=str.charAt(i);
		}
		System.out.println("revrsed String: "+rev);
		if(str.equals(rev)){
			System.out.println("palindrome: "+rev);
		}
		else{
			System.out.println("not a palindrome : "+rev);
		}
		
		
		
	}
}
