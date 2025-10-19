//import java.util.Scanner;
import java.util.Arrays;
class Array
{
	public static void main(String[] args) 
	{
		/*int arr[]={10,20,30,40,50};
		for(int i:arr)
			System.out.print(i+" ");*/
			/*Scanner sc=new Scanner(System.in);
			System.out.println("enter the number of values in an array");
			int a=sc.nextInt();	
			
			int arr[]=new int[a];
			for(int i=0; i<arr.length ; i++){
				System.out.println("Enter the elements: ");
				arr[i]=sc.nextInt();
				
			}
			for(int i=0; i<arr.length;i++){
				System.out.print(arr[i]+" ");
				
			}*/
			
			//sum of array elements
			/*int arr[]={6,5,4 ,3,5,6,7};
			int sum=0;
			for(int i:arr){
				sum+=i;
			}
			System.out.print(sum+" ");*/
			
			// copying of elements in a one array to another array
			
			/*int arr[]={6,5,4,3,5,6,7};
			int copy[]=new int[arr.length];
			copy=arr;
			for(int i:copy){
				
				System.out.print(i+" ");
			}*/
			// Assending oredr with out using sort method
			/*int arr[]={6,5,4,3,5,6,7};
			for(int i=0;i<arr.length-1;i++){
				if(arr[i]<arr[i+1])
				{
					int temp=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=temp;
					i=-1;
				}
			}
				for(int i:arr){
				System.out.print(i+" ");
				}*/
				
				//descending order with out using sort method
				
				/*int arr[]={6,5,4,3,5,6,7};
				for(int i=0;i<arr.length-1;i++){
					if(arr[i]>arr[i+1]){
						int temp=arr[i];
					     arr[i]=arr[i+1];
						 arr[i+1]=temp;
						 i=-1;
					}
				}
				for(int i:arr){
					System.out.print(i+" ");
				}*/
				
				//ascending order using sort method 
				
				/*int arr[]={6,5,4,3,5,6,7};
				Arrays.sort(arr);
				for(int i: arr){
					System.out.print(i+" ");
				}*/
				
				// descending order of an array using sort method
				/*int arr[]={6,5,4,3,5,6,7};
				Arrays.sort(arr);
				for(int i=arr.length-1;i>=0;i--){
					System.out.print(arr[i]+" ");
				}*/
				
				/*Q) Write a java program to display first three highest elements from given array?

                      input:
	                      7 2 5 9 1 6 8 4

                      output:
	                       9 8 7*/
						   
						  /* int arr[]={7, 2, 5, 9, 1, 6 , 8, 4};
						   Arrays.sort(arr);
		                   System.out.println(arr[arr.length-1]+" "+arr[arr.length-2]+" "+arr[arr.length-3]);*/
						  

				
				//even numberusing arrays
				/*int arr[]={6,5,4,3,5,6,7};
				for(int i=0;i<arr.length;i++){
					if(arr[i]%2==0){
						System.out.println(arr[i]+" ");
					}
				}*/
				
				
				//reverse of a given array
				/*int arr[]={6,5,4,3,5,6,7};
				for(int i=arr.length-1;i>=0;i--){
					System.out.print(arr[i]+" ");
				}*/
				
				//prime numbersof an array
				
				/*int arr[]={6,5,4,3,5,6,7,9};
				
				for(int n: arr){
					boolean flag=true;
					for(int i=2;i<=n/2;i++){
						if(n%i==0){
							flag=false;
							break;
						}
						
					}
					if(flag==true){
						System.out.print(n+" ");
					}
				}*/
				
				 // highest value of given array
					/*int arr[]={6,5,4,3,5,6,7};
					int max=arr[0];
					for(int i : arr){
					if(i>max){
						max=i;
					}
					
					}
					System.out.print(max);*/
					
					// least value of given array
					/*int arr[]={6,5,4,3,5,6,7};
					int min=arr[0];
					for(int i: arr){
						if(i<min){
							min=i;
						}
					}System.out.print(min);*/
				
				
		//Q) Write a java program to seggregate array elements?
		
		/*int[] arr = {1,0,1,0,0,1,1,0,1,0};
		
		int index=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				int temp = arr[i];
				arr[i]=arr[index];
				arr[index]=temp;
				
				index++;
			}
		}
		
		for(int i : arr)
		{
			System.out.print(i+" ");
		}*/
		



       /*Assignment 
        ==========
           Q) Write a java program to display duplicate elements from given array?

          input:
	         5 9 6 4 2 3 6 5 9 

       output:
	            5 9 6 */

     /* int arr[]={5,9,6,4,2,3,6,5,9};
	  for(int i=0; i<arr.length;i++){  
		for(int j=i+1; j<arr.length;j++){
			if(arr[i]==arr[j]){
				System.out.print(arr[i]+" ");
			}
			
			
		}
	  }*/
	  
	  
	  /*Q) Write a java program to display pair of elements equals to given sum ?

        input:
	         arr = 8 1 9 6 2 7 5
	         sum = 10
       output
	       8 2 
	       1 9 */
		   
		  /* int arr[]={8 ,1 ,9 ,6 ,2 ,7 ,5};
		   int sum=10;
		   for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]+arr[j]==sum){
					System.out.println(arr[i]+" "+arr[j]+" ");
				}
			}
		   }*/
		   
		   
/*Q) Write a java program to identify and print all elements in an array that are greater
than both their immediate predecessors and successors, considering the first and
last elements as having only one neighbor?

    Input:
	   1 3 20 4 75 0 90
   Output:
	   20 75 90*/
	   
	   
	   /*int arr[]={1 ,3 ,20, 4, 75, 0, 90};
	   if(arr[0]>arr[1]){
		System.out.print(arr[0]);
	   }
	   for(int i=1; i<arr.length-1;i++){
		if(arr[i]>arr[i+1]&&arr[i]>arr[i-1])
		   {
			System.out.print(arr[i]+" ");
		   }
	   }
	   if(arr[arr.length-1]>arr[arr.length-2]){
		
		System.out.print(arr[arr.length-1]);
	   }*/
	   
	  
	  
	  /*Q) Write a java program to display triplets of elements equals to given sum ?

                 input:
	                arr = 8 1 9 6 2 7 5
	                sum = 10
                 output
	                1 2 7*/
					
					/*int arr[]={8,1,9,6,2,7,5};
					int sum=10;
					for(int i=0; i<arr.length; i++){
						for(int j=i+1; j<arr.length; j++){
							for(int k=j+1; k<arr.length; k++){
								if(arr[i]+arr[j]+arr[k]== sum){
									System.out.print(arr[i]+" "+arr[j]+" "+arr[k]);
								}
							}
						}
					}*/
					
		
		/*Q) Write a java program to find out leader elements from given array?

       input:
	      3 7 42 9 16 4 8

       output:
	      42 16 8*/
					
				/*int arr[]={3 ,7, 42, 9, 16, 4, 8};
				for(int i=0;i<=arr.length;i++){
					boolean flag=false;
					
						for(int j=i+1; j<arr.length; j++){
							if(arr[i]>arr[j]){
								flag=true;
							}
							else{
						       break;	
							}
						}
				
							if(flag==true){
								System.out.print(arr[i]+" ");
							}
				}
							System.out.println(arr[arr.length-1]);*/
				
						
					
					
		/*Q) Write a java program to find missing elements from given array?

         input:
	       6 1 7 3 5 2 

        output:
	         4*/
			 
			 /*int arr[]={6,1, 7, 3, 5, 2 };
			 int sum_arr=arr.length+1;
			 int sum=(sum_arr*(sum_arr+1))/2;
			 for(int i:arr){
				sum-=i;
			 }
			 System.out.println(sum+" ");*/
			 
     
				 
		/*Q) Write a java program to display unique elements from given array?

         input:
	          5 2 3 9 6 1 3 2 5 7 

         output:
	           9 6 1 7*/
			   
			   /*int arr[]={5, 2 ,3, 9 ,6 ,1, 3 ,2 ,5, 7 };
			   for(int i=0; i<arr.length;i++){
				   int count=0;
				for(int j=0; j<arr.length; j++){
					if(arr[i]==arr[j])
					{
						count++;
					}
				}
				if(count==1){
					System.out.print(arr[i]+" ");
				}
			   }*/
			   
			/*Q) Write a java program to find out most repeating element from given array?

                input:
	              5 2 9 1 2 6 2 7 2 4 9 2 

               output:
	               2 repeating for 5 times*/
				   
				   /*int arr[]={5,2, 9, 1, 2, 6, 2, 7, 2, 4, 9, 2};
				   int element=0;
				   int max_count=0;
				   for(int i=0; i<arr.length;i++){
					   int count=0;
					for(int j=0; j<arr.length; j++){
						if(arr[i]== arr[j]){
							count++;
						}	
					}
					if( count>max_count){
						max_count=count;
						element=arr[i];
					}
				   }
				   
				   System.out.println(element+"is repeaning "+ max_count+" of times" );*/
				   
				   
/*Q) Write a java program to determine the smallest number of coins needed to total 
86 rupees. Use the denominations provided in the array {1,2,5,10}? 
 
Output: 
 	1 coin(s) of 1 rupee(s) 
 	1 coin(s) of 5 rupee(s) 
 	8 coin(s) of 10 rupee(s)*/
	
	/*int[] denominations={1,2,5,10};
	int amount =86;
	int[] result=minimumCoins(denominations,amount);
	for (int i=0;i<result.length ;i++ ){
		if(result[i]>0)
		{
			System.out.println(result[i]+" coin(s) of"+denominations[i]+"rupee(s)");
		}
	}
	}

	public static int[] minimumCoins(int[] denominations, int amount){
		int[] coinsCount= new int[denominations.length];
		for(int i=denominations.length-1; i>=0; i--){
			coinsCount[i]=amount/denominations[i];
			amount= amount % denominations[i];
		}
		return coinsCount;
		
		
	}*/
	
				   
	/*Q) Write a java program to merge two arrays and display them in sorting order?

input:
	5 1 3 2 4 
	9 6 8 7 10
output:
	1 2 3 4 5 6 7 8 9 10*/
	
	
	/*int arr1[]={5,1,3,2,4};
	int arr2[]={9,6,8,7,6};
	int size1=arr1.length;
	int size2=arr2.length;
	arr1=Arrays.copyOf(arr1, size1+size2);
	int j=0;
	for(int i=size1; i<arr1.length;i++){
		arr1[i]=arr2[j++];
	}
	Arrays.sort(arr1);
	System.out.print(Arrays.toString(arr1));*/
	
				   
/*Q) Write a java program to insert given element on a given index of an array?

input:
	arr = 7 9 6 1 2 8 
	ele = 10 
	index = 2

output:
	7 9 10 6 1 2 8 */




		/*int[] arr = {7,9,6,1,2,8}; 
		int ele = 10;
		int index = 2;
		
		arr = Arrays.copyOf(arr,arr.length+1);	
		
		for(int i= arr.length-1;i>=index;i--)
		{
			arr[i]=arr[i-1];
		}
		arr[index]=ele;
		
		//display 
		for(int i: arr)
		{
			System.out.print(i+" ");
		}*/


			
	}			
	
}


/*Q) Write a java program to delete first occurance of a given element in positive integer array?

input:
	arr = 7 2 9 2 4 8 2 6 
	ele = 2
output:
	7 9 2 4 8 2 6 

import java.util.Arrays;
class Test  
{
	public static void main(String[] args) 
	{
		int[] arr = {7,2,9,2,4,8,2,6}; 
		int ele = 2;
		int index = findIndex(arr,ele);
		
		for(int i=index;i<arr.length-1;i++)
		{
			arr[i]=arr[i+1];
		}
		
		arr = Arrays.copyOf(arr,arr.length-1);
		//display 
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}
	//callie method 
	public static int findIndex(int[] arr,int ele)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==ele)
			{
				return i;
			}
		}
		return -1;
	}
}
*/