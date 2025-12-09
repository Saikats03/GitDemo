class X implements Runnable
{
	public void run()
	{
		System.out.println("HII");
	}
}
class MyThread
{
	public static void main(String a[])
	{
		X ob=new X();
		Thread T=new Thread(ob);
		T.start();
	}
}