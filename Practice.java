class Practice 
{
	public static void main(String[] args) 
	{
		int arr[]={10,20,30,40,70, 50,60,80, 90};
		for(int i=0;i<arr.length-1;i++){
			if(arr[i]>arr[i+1])
			{
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
				i=-1;
			}
		
		}
			System.out.println(arr[arr.length-1]+" "+arr[arr.length-2]+" "+arr[arr.length-3]);
		
		
	}
}
