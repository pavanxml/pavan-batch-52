class MyRunnable implements Runnable 
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Child-method");
		}
	}
}
class Threads2
{
	public static void main(String[] args)
	{
		MyRunnable r=new MyRunnable();
		Thread t=new Thread(r);
		//new Thread
		t.start();
		for(int i=1;i<=5;i++)
		{
			System.out.println("parent-method");
		}
	}
}