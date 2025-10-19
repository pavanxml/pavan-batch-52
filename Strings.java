import java.util.Arrays;
class Strings 
{
	public static void main(String[] args) 
	{
	
	 //Q) Write a java program to find out length of a string?
	 
	 /*String str="Pavan";
	 int len=str.length();
	 System.out.println(len);*/
	 
	 //Q) Write a java program to convert lowercase to uppercase string?
	 
	 /*String str="pavan";
	 str=str.toUpperCase();
	 System.out.println(str);*/
	 
	 //Q) Write a java program to convert uppercase to lowercase string?
	 
	 /*String str="PAVAN";
	 str=str.toLowerCase();
	 System.out.println(str);*/
	 
	 //Q) Write a java program to compare two strings?
	 
	 /*String str1="pavan";
	 String str2="pavan";
	 if(str1.equals(str2)){
		System.out.println(str1);
	 }*/
	 //Q) Write a java program to compare two strings using Ignore case?
	
	 /*String str1="pavan";
	 String str2="PAVAN";
	 if(str1.equalsIgnoreCase(str2)){
		System.out.println("both are equal");
	 }
	 else{
		System.out.println("both are not equals");
	 }*/
	 
	 
	 //Q) Write a java program to display the string character by character?
	 
	 /*String str="pavan";
	 for(int i=0;i<str.length();i++){
		char ch=str.charAt(i);
		System.out.println(ch);
	 }*/
	 
	 //Q) Write a java program to trim the string?
	 
	 /*String str="  pavan raghava  ";
	 str=str.trim();
	 System.out.println(str);*/
	 
	 //Q) Write a java program to sort the string?
	 
	 /*String str="pavan";
	 char[] ch=str.toCharArray();
	 Arrays.sort(ch);
	 str="";
	 for(char c:ch){
		 str+=c;
	 }
		
		System.out.println(str);*/
		
	
	//Q) Write a java program to remove special characters from given string?
	
	/*String str="pa@@va&n$#";
	
	str=str.replaceAll("[^A-Za-z0-9]","");
	
	System.out.println(str);*/
	
	
	//Q) Write a java program to remove spaces from given string?
	
	/*String str="  pa  va  n  ";
	str=str.replaceAll("\\s","");
	System.out.println(str);*/
	
	
	//Q) Write a java program to concatinate two strings?
	
	/*String str1="pavan";
	String str2="raghava";
	String str3="kumar";
	str1=str1.concat(str2);
	str1=str1.concat(str3);
	System.out.println(str1);*/
	
	
	//*Q) Write a java program to concatinate two strings?

           /*input:
	           pavan12
	           raghava28
          output:
	           pavanraghava40*/
			   
			   
			   /*String str1="pavan18";
			   String str2="raghava45";
			   String word1=str1.replaceAll("[^a-zA-z]","");
			   int num1=Integer.parseInt(str1.replaceAll("[^0-9]",""));
			   String word2=str2.replaceAll("[^a-zA-Z]","");
			   int num2=Integer.parseInt(str2.replaceAll("[^0-9]",""));
			   String word=word1+word2;
			   int num=num1+num2;
			   System.out.println(word+num);*/
			   
	      // Q) Write a java program to display the string in a given format?

                 /*  input:
	                    pavan.txt 

                   output:
	                    txt */
						
				/*String str1="pavan.txt";
				int index=str1.indexOf(".");
				String str2=str1.substring(index+1);
				System.out.println(str2);*/
				
				
				//Q) Write a java program to perform right rotation of a string?

                  /*input:
	                 str = ihubtalent 
	                 cnt = 2
                 output:
	                 ubtalentih*/
					 
					 /*String str="ihubtalent";
					 int count=4;
					 String word1=str.substring(count);
					 String word2=str.substring(0,count);
					 String word=word1+word2;
					 System.out.println(word);*/
				
		//Q) Write a java program to find out number of digits , perform sum of digits and find out that number is even or odd?

                        /*input:
	                         NEX123
                       output:
	                         No of Digits : 3
	                         Sum of Digits : 6
	                         It is even number */
							 
					String str="pavan123";
					String str1=str.replaceAll("[^0-9]","");
					System.out.println("No of Digits:"+str1.length());
					for(int )
					
							 
		

				
				
				
				
				
				
				
				
				
				


	
	
	
	
	
	
	
	
	
	
	
	

	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	}
	
}
