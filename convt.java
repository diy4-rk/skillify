import java.util.*;
class convt
{
 public static void main(String args[])
 {
  int num,base;
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter a number :");
  num=ob.nextInt();
  System.out.print("Enter the base value : ");
  base=ob.nextInt();
  System.out.print("The converted value is : ");
  if(num==0)
  {
  System.out.print(0);
  }
  else
  {
  convert(num,base);
  }
 }

  static void convert(int num,int base)
  {
   int rem=num%base;
   if(num==0)
   return;
   convert(num/base,base);
    if(rem<10)
    System.out.print(rem);
    else
    {
     char x=(char)(rem-10+'A');
     System.out.print((char)x);
    }
  }
}