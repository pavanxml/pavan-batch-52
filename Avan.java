// missing element in java
class  Avan
{
	public static void main(String[] args) 
	{
	  int []arr={1,2,3,5,6};
	  int sum2=arr.length+1;
	  int sum=sum2*(sum2+1)/2;
	  for(int i=0;i<arr.length;i++)
		{
		 sum-=arr[i];
		 
		}
	System.out.println(sum);
	}
}
