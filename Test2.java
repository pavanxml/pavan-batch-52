class Test2 
{
	public static void main(String[] args) 
	{
		String str="NEX123";
		String newStr = str.replaceAll("[^0-9]","");
		
		System.out.println("No of Digits :"+newStr.length());
		
		int sum=0;
		for(int i=0;i<newStr.length();i++)
		{
			int n = Character.getNumericValue(newStr.charAt(i));
			sum+=n;
		}
		System.out.println("Sum of Digits :"+sum);
		
		if(sum%2==0)
			System.out.println("It is even number");
		else
			System.out.println("It is odd number");
	}
}

