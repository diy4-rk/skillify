import java.util.*;
class Even implements Runnable
{
 int limit;
 Even(int n)
 {
  limit=n;   
 }
  public void run()
  {
  for(int i=2;i<=limit;i=i+2)
   {
    System.out.println("Even : "+i);
   }
  }
}

class Odd implements Runnable
{
 int limit;
 Odd(int n)
 {
  limit=n;
 }
public void run()
{
 for(int i=1;i<=limit;i=i+2)
 {
  System.out.println("Odd : "+i);
 }
}
}

public class Multithread
{
 public static void main(String args[])
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter the limits : ");
  int n=ob.nextInt();
  Even e=new Even(n);
  Odd o=new Odd(n);
  Thread t1=new Thread(e);
  Thread t2=new Thread(o);
  t1.start();
  t2.start();
 }
}