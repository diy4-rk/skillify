import java.util.*;
interface Volume
{
 double pi=3.14;
 void readdata();
 void dispvolume();
}

class Sphere implements Volume
{
 double r,vol;
 public void readdata()
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter the radius of sphere : ");
  r=ob.nextDouble();
  }
 public void dispvolume()
 {
  vol=(4.0/3.0)*pi*r*r*r;
  System.out.println("Volume of sphere : "+vol);
 }
}

class Cylinder implements Volume
{
 double r,h,vol;
 public void readdata()
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter the radius and height of cylinder : ");
  r=ob.nextDouble();
  h=ob.nextDouble();
 }
 public void dispvolume()
 {
  vol=pi*r*r*h;
  System.out.println("Volume of cylinder : "+vol);
 }
}

public class Ifvol
{
 public static void main(String args[])
 {
  Sphere sp=new Sphere();
  Cylinder cy=new Cylinder();
  sp.readdata();
  sp.dispvolume();
  cy.readdata();
  cy.dispvolume();
 }
}
