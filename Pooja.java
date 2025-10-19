import java.util.Scanner;
public class Pooja{
static int i;
static int j;
       int p;
       int q;
public static Pooja one(){
Scanner sc=new Scanner(System.in);
System.out.println("enter the I value");
i=sc.nextInt();
System.out.println("enter the J values");
j=sc.nextInt();
System.out.println("enter the P values");
int a=sc.nextInt();
System.out.println("enter the Q value");
int b=sc.nextInt();
System.out.println(i+j);
Pooja t=new Pooja();
t.p=a;
t.q=b;
System.out.println(t.p+t.q);
return t;
}
public void two(){
System.out.println(i*j);
System.out.println(i*q);
}
public static void main(String[] args){

Pooja t=one();
t.two();

}
}