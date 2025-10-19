class MyThread extends Thread
{
}


class Threads1
{
	public static void main(String[] args) 
	{
		System.out.println(Thread.currentThread().getName());
		MyThread t= new MyThread();
		System.out.println(t.getName());
		Thread.currentThread().setName("Ramarao");
		System.out.println(Thread.currentThread().getName());
		t.setName("pavan");
			System.out.println(t.getName());
	}
}
