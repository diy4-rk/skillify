import java.util.*;
class volcal
{
 double vol(double s)
 {
  return s*s*s;
 }
 double vol(double l,double b,double h)
 {
  return l*b*h;
 } 
 double vol(double r,double hc)
 {
 return 3.14*r*r*hc;
 }
}
 public class volume
 {
  public static void main(String args[])
  {
   Scanner ob=new Scanner(System.in);
   volcal vc=new volcal();
   System.out.print("Enter sidelength of cube : ");
   double s=ob.nextDouble();
   System.out.println("Volume of cube = "+vc.vol(s));
   System.out.print("Enter length,breadth and height of rectangle : ");
   double l=ob.nextDouble();
   double b=ob.nextDouble();
   double h=ob.nextDouble();
   System.out.println("Volume of rectangle ="+vc.vol(l,b,h));
   System.out.print("Enter radius and height of cylinder : ");
   double r=ob.nextDouble();
   double hc=ob.nextDouble();
   System.out.println("Volume of cylinder = "+vc.vol(r,hc));
  }
 }