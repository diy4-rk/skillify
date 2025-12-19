import java.util.*;
abstract class shape
{
 abstract double area();
 }
abstract class twodim extends shape{}
abstract class threedim extends shape{}
class square extends twodim
{
 double s;
 square(double s)
 {
  this.s=s;
 }
 double area()
 {
  return s*s;
  }
 }

class sphere extends threedim
{
 double r;
 sphere(double r)
 {
  this.r=r;
  }
 double area()
 {
  return 4*3.14*r*r;
 }
}
class cube extends threedim
{
 double s;
 cube(double s)
 {
  this.s=s;
  }
 double area()
 {
  return 6*s*s;
  }
 }
class triangle extends twodim
{
 double b,h;
 triangle(double b,double h)
 {
  this.b=b;
  this.h=h;
 }
double area()
{
 return 0.5*b*h;
 }
}
public class sarea
{
 public static void main(String args[])
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter sides of a square : ");
  double s=ob.nextDouble();
  square sq=new square(s);
  System.out.println("Area of square : "+sq.area());
  System.out.print("Enter base and height of triangle : ");
  double b=ob.nextDouble();
  double h=ob.nextDouble();
  triangle tri=new triangle(b,h);
  System.out.println("Area of triangle : "+tri.area());
  System.out.print("Enter radius of sphere: ");
  double r = ob.nextDouble();
  sphere sp = new sphere(r);
  System.out.println("Surface area of sphere: " + sp.area());
  System.out.print("Enter sides of cube : ");
  double c=ob.nextDouble();
  cube cu=new cube(c);
  System.out.println("Surface area of cube : "+cu.area());
 }
}