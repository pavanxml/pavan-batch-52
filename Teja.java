import java.util.Date;// it is explicit
public class Teja{

 static int i=10;// static varible
 static int j=20;
int p;
int q;

public static void hero(int s){
int a=i*j;// static method
int b=i+j;
System.out.println(a+"\n"+b);
}
public void mani(int o){
 p=i*i;//non-static method
q=j*j;
System.out.println(p+"\n"+q);
}
public static void main(String[] args){
Naga g=new Naga();
g.display();
Teja t=new Teja();
t.mani(10);
hero(20);
int l=10;
int m=20;
int k;
 k=l+m;
System.out.println(k);
}

static class Naga{
int x=10;
int y=20;
int n=x+y;
public void display(int... h){
System.out.println(n);
}
}
}
class Ram{
static public void main(String[] pavan){
System.out.println("hii");
java.util.Date d=new java.util.Date();// fully qualified name
System.out.println(d);
}
}


class Kitki{
public static void main(String[] args){
Date d=new Date();
System.out.println(d);
}} 
class Niyaz{//import.jav.uitl.* it is a implicit
public static void main(String[] args){
Date d=new Date();
System.out.println(d);
}} 


