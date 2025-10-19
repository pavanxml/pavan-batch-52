//2) By implementing Runnable interface 
class  MyRunnable implements Runnable
{
	public void run(){
		for(int i=1;i<=5;i++)
		{
		int a=10;
		int b=20;
		System.out.println(a+b);
		}
	}
	
	
}
class Threads
{
	public static  void main(String[] args){
		MyRunnable r=new MyRunnable();
		Thread t=new Thread(r);
		t.start();
		for(int i=1;i<=5;i++)
		{
		int a=100;
		int b=200;
	    int c=a+b;
		if(c%2==0){
		System.out.println(c+" is even number");
		
		}
		else{
			System.out.println(c+" is not even numebr");
		}
		}
		
		
	}
}
