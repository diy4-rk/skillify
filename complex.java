import java.util.*;
class complex
{
 int real,img;
 complex()
 {
  real=0;
  img=0;
 }
 complex(int x, int y)
 {
  real=x;
  img=y;
 }
 complex addComplex(complex a, complex b)
 {
  real=a.real+b.real;
  img=a.img+b.img; 
  return this;
 }
 void display()
 {
  System.out.print(real+" + "+img+"i");
 }
 public static void main(String args[])
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter real and imaginary part of first complex number : ");
  int a=ob.nextInt();
  int b=ob.nextInt();
  complex c1=new complex(a,b);
  System.out.print("Enter real and imaginary part of second complex number : ");
  int c=ob.nextInt();
  int d=ob.nextInt();
  complex c2=new complex(c,d);
  complex c3=new complex();
  System.out.print("Sum of two complex number is : ");
  c3.addComplex(c1,c2);
  c3.display();
 }
}