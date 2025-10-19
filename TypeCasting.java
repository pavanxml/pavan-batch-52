class TypeCasting 
{
	public static void main(String[] args) 
	{
		byte a=10;
		short b= a;
		int c=b;
		long d=c;
		float e=d;
		double f=e;
		char g='h';
		boolean h= true;
		System.out.println(a+" "+b+" "+c+" "+d+" "+e+" "+f+" "+g+" "+h);
		long i=10;
		int j=(int)i;
		short k=(short)j;
		byte l=(byte)k;
		double m=(double)l;
		float n=(float)m;
		char o='i';
		boolean p= false;
		
		System.out.println(i+" "+ j+" "+k+" "+l+" "+m+" "+n+" "+o+" "+p);
		


		
		
		
	}
}