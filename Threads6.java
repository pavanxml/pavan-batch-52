class Mythread extends Thread
{
	public void run(){
		for(int i=1; i<=5;i++){
		
		
		System.out.println("child-Thread");
		}
	}
}
class Threads6
{
	public static void main(String[] args) throws InterruptedException
	{
		Mythread t=new Mythread();
		t.start();
		t.join();
		for(int i=0;i<=5;i++){
			System.out.println("Parent-thread");
		}
	}
}
