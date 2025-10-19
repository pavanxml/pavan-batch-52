import java.util.Scanner;
class Operators
{
	/*public static void square(){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		double d=(double)Math.pow(a,2);
		System.out.println(d);
	}
	public void cube(){
		Scanner sc=new Scanner(System.in);
		int b=sc.nextInt();
		double c=(double)Math.pow(b,3);
		System.out.println(c);
		
	}*/
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		//unary Trcky question 
		
		/*int a=10;
		int	b=20;
		int c = ++a;//unary
		int d=--b;
		int f= ++a - b++ + --c + ++d + a++ + --c +a+b+c+d;//106
		int e=-7;
		int g=--e + e++ - --e;//unary//-8
		System.out.println(f+""+g);//unary  */

		
		//assignment Operatots
		
		/*System.out.println("enter the value:");//assignment Operatotsit is dynamic way
		int i=sc.nextInt();
		System.out.println(i);
		System.out.println("enter the value:");
		i+=sc.nextInt();
		System.out.println(i);
		System.out.println("enter the value:");
		i-=sc.nextInt();
		System.out.println(i);
		System.out.println("enyter the value:");
		i*=sc.nextInt();
		System.out.println(i);
		System.out.println("enter the value:");
		i/=sc.nextInt();
		System.out.println(i);
		System.out.println("enter the value:");
		i%=sc.nextInt();
		System.out.println(i);
		
		*/
		//Terinary Operator
		
		/*
		String str3=((10&1)==0)  ? "even number":"odd number";
		System.out.println(str3);
		String str1=(false)  ? "hii":"bye";
		System.out.println(str1);
		String str2=(false & true)  ? "hii":"bye";
		System.out.println(str2);
		String str=(true)  ? "hii":"bye";
		System.out.println(str);
		int n=(5>10)? 5:10;
		System.out.println(n);
		System.out.println("enter the first value");
		int k=sc.nextInt();
		System.out.println("enter the second value");
		int l=sc.nextInt();
		int p=(k>l)?k:l;
		System.out.println("greatestof two:"+p);
		System.out.println("enter the third value");
		int r=sc.nextInt();
		int s=(k>l)?((k>r) ? k:r):((l>r)?l:r);
		System.out.println("greatrest of three:"+s);*/
		
		//Logical Operators &&,||,!
		
		
		/*boolean a=5>2 && 6>3;
		System.out.println(a);
		boolean b = !(5>20);
		System.out.println(b); 
		System.out.println(true && true); // true 
		System.out.println(true && false); // false 
		System.out.println(false && true); // false 
		System.out.println(false && false); // false */
		
		//Bit-wise Operator : (&,|,^,~)::-it is deals with binary numbers(8 4 2 1)
		
		/*System.out.println("enter the i value:");
		int i=sc.nextInt();
		System.out.println("enter the j value");
		int j=sc.nextInt();
		int k=~(i|j);
		int l=i&j;
		int m=i^j;
		System.out.println(k+"\n"+l+"\n"+m);*/
		
		//shift operator(left shift(num/2) & right shift(num*2)
		
		/*System.out.println("enter the value:");
		int i=sc.nextInt();
		System.out.println("enter the value");
		int j=sc.nextInt();
		int l=i>>2; //i/(2*1)
		int k=i>>2; //i/(2*2)
		int m=i<<2; //i(2*2)
		int n=i<<1; //i(2*1)
		System.out.println(l+"\n"+k+"\n"+m+"\n"+n);*/
		
		//Arthematic operators(+,-,*,/,%)
		
		/*System.out.println("enter the value:");
		int i=sc.nextInt();
		System.out.println("enter the value");
		int j=sc.nextInt();
		int l=i+j;
		int k=i-j; 
		int m=i*j; 
		int n=i/j; 
		int p=i%j;
		System.out.println(l+"\n"+k+"\n"+m+"\n"+n+"\n"+p);*/	
		
		//Relational operators(<,>,<=,>=,==,!=)
		
		System.out.println("enter the value");
		int a=sc.nextInt();
		System.out.println("enter the second value");
		int b=sc.nextInt();
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a<=b);
		System.out.println(a>=b);
	}
}
