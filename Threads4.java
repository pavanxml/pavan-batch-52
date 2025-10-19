class Mythread extends Thread
{
	public void run(){
		for(int i=1; i<=5;i++){
		
		System.out.println(Thread.currentThread().isDaemon());
		System.out.println("child-Thread");
		}
	}
}
class Threads4
{
	public static void main(String[] args) 
	{
		Mythread t=new Mythread();
		t.setDaemon(true);
		t.start();
		for(int i=0;i<=5;i++){
			System.out.println("Parent-thread");
		}
	}
}
