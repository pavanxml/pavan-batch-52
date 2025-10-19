class Van
{
	
	public static void main(String[] args) 
	{
		String str="ABBCCCDDDD";
		char char1=0;
		int temp=0;
		
		for(int i=0; i<=str.length()-1;i++){
			int count=0;
		for(int j=0; j<=str.length()-1;j++){
			if(str.charAt(i)==str.charAt(j)){
				count++;
			}
		}
		
		char1=str.charAt(i);
			
		
		if(count>temp){
			temp=count;
			System.out.println(char1+" is repeating "+temp+" times");
		}
		}
		
	}
}
