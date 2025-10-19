class MyThread extends Thread
{
	
} 

class Threads3
{
	public static void main(String[] args) 
	{
		System.out.println(Thread.currentThread().getPriority());
		System.out.println(Thread.currentThread().getName());
		MyThread t=new MyThread();
		System.out.println(t.getPriority());
		System.out.println(t.getName());
		Thread.currentThread().setPriority(10);
		System.out.println(Thread.currentThread().getPriority());
		t.setPriority(4);
		System.out.println(t.getPriority());
		Thread.currentThread().setName("ramarao");
		System.out.println(Thread.currentThread().getName());
		t.setName("pavan");
		System.out.println(t.getName());
		
	}
}
