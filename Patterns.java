class Patterns
{
	public static void main(String[] args) 
	{//*left side patterns*
		
		/*for(int i=1;i<=4;i++){
			if(i%2!=0){
			for(int j=1;j<=i;j++){
				System.out.print(j+" ");         
			}
			}
			else{
				for(int j=i;j>=1;j--){
					System.out.print(j+" ");
				}
			}
			System.out.println();*/
			
			/*for (int i=4;i>=1 ;i--)
			{
				for(int j=1; j<=i;j++){
					System.out.print(i+" ");
				}
				System.out.println();
			}*/
			
		/*for(int i=1; i<=4;i++){
			for(int j=1;j<=i;j++){
				System.out.print("* ");
			}
			System.out.println();
		}*/
		/*int n=2;
		for(int i=1;i<=4;i++){
			
			for(int j=1;j<=i;j++){
				
					System.out.print(n+" ");
				 n+=2;
				
			}
			System.out.println();
		}*/
	/*int n=1;
	for(int i=1;i<=4;i++){
		for(int j=1;j<=i;j++){
			
			
				if(n<=9){
					System.out.print(n++ +" ");
				}
				else{
					System.out.print(0+" ");
				}
		
		}
		System.out.println();
	}*/
	
	//prime number
	
	int n=2;
	for(int i=1;i<=4;i++){
		for(int j=1;j<=i;j++){
			while(true)
				{
				boolean flag=true;
				for(int k=2;k<=n/2;k++)
					{
					if(n%k==0)
						{
						flag=false;
						break;
					}
				}
				if(flag == true){
					System.out.print(n+" ");
						n++;
						break;
						
				}
				else{
					n++;
				}
			}
		
		}
		System.out.println();
	
	}
	
	//*Right side pattern*
	
	/*for(int i=1;i<=4;i++)
		{
		for(int j=4;j>i;j--)
			{
			System.out.print("  ");
		}
		for(int j=1;j<=i;j++)
			{
			System.out.print(i+" ");
		
		}
		System.out.println();
	}*/
	
	/*for(int i=1;i<=4;i++){
		for(int j=4;j>i;j--){
			System.out.print("  ");
		}
		for(int j=1;j<=i;j++){
			System.out.print("* ");
		}
		
		System.out.println();	
	}	
	for(int i=3;i>=1;i--){
		for(int j=4;j>i;j--){
			System.out.print("  ");
		}
		for(int j=1;j<=i;j++){
			System.out.print("* ");
		}
		
		System.out.println();	
	}*/
	
	// pyramid pattens
	
	/*for(int i=1;i<=4;i++){
		for(int j=4;j>i;j--){
			System.out.print("  ");
		}
		for(int j=1;j<=i;j++){
			System.out.print(j+" ");
		}
		for(int j=i-1;j>=1;j--){
			System.out.print(j+" ");
		}
		System.out.println();
	}*/
	/*for(int i=1;i<=4;i++){
		for(int j=4;j>i;j--){
			System.out.print("  ");
		}
		for(int j=1; j<=i;j++)
		{
			System.out.print("* ");
		}
		for(int j=i-1;j>=1;j--){
			System.out.print("* ");
		}
		System.out.println();
	}*/
	/*for(int i=4;i>=1;i--){
		for(int j=4;j>i;j--){
			System.out.print("  ");
		}
		for(int j=1;j<=i;j++){
			System.out.print("* ");
		}
		for(int j=i-1;j>=1;j--){
			System.out.print("* ");
		}
		System.out.println();
	}*/
	/*for(int i=1;i<=4;i++){
		for(int j=1;j<=i;j++)
		{
			System.out.print("* ");
		}
		
			for(int j=4;j>i;j--){
				System.out.print("  ");
				
			}
			for(int j=i;j>=1;j--){
				System.out.print("* ");
			}
			System.out.println();
			
		}*/
	}
	
}


