class Mythread extends Thread
{
	public void run(){
		for(int i=1; i<=5;i++){
		System.out.println("child-Thread");
		try{
			Thread.sleep(2000);
		}
		catch(InterruptedException e){
			e.printStackTrace();
		}
			
		}
	}
}
class Threads7
{
	public static void main(String[] args) 
	{
		Mythread t=new Mythread();
		t.start();
		for(int i=0;i<=5;i++){
			System.out.println("Parent-thread");
		}
	}
}
