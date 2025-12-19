import java.util.*;
class Num
{
 int num;
 Num(int n)
 {
  num=n;
  }

  int sum()
  {
   int sum=0;
   int n=num;
   while(n>=0)
   {
     sum+=n%10;
     n=n/10;
    }
    return sum;
   }

   int rev()
   {
    int rev=0;
    int n=num;
    while(n>=0)
    {
      rev=rev*10+(n%10);
      n=n/10;
     }
     return rev;
    }
 }

public class Reverse
 {
  public static void main(String args[])
 {
  Scanner ob= new Scanner(System.in);
  int n=ob.nextInt();
  System.out.print("Enter a num: ");
  Num obj=new Num(n);
  System.out.print("Sum of digits = "+obj.sum());
  System.out.print("Reverse of number = "+obj.rev());
 }
 }