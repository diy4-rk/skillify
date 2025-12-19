import java.util.*;
class tri
{
 public static void main(String args[])
 {
  float s, a, b, c;
  System.out.println("Enter the sides of a triangle : ");
  Scanner ob=new Scanner(System.in);
  a=ob.nextFloat();
  b=ob.nextFloat();
  c=ob.nextFloat();
  if((a+b)>c&&(a+c)>b&&(b+c)>a)
  {
   if(a==b&&b==c)
   {
    System.out.println("It is an equilateral triangle");
    }
    else if((a==b)&&(a!=c)||(a==c)&&(a!=b)||(b==c)&&(b!=c))
    {
     System.out.println("It is an isosceles triangle");
     }
     else
     {
      System.out.println("It is an scalene triangle");
      }

    s=((a+b+c)/2);
    double area=Math.sqrt((s*(s-a))*(s-b)*(s-c));
    System.out.println("Area = "+area);
    
   }
   else
   {
    System.out.println("It is not a triangle");
    }
  }
 }