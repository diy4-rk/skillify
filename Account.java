import java.util.*;
class MinBalExp extends Exception
{
  public String toString()
  {
   return"Minimum Balance Exception";
  }
}
class Account
{
 public static void main(String args[])
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter the name : ");
  String name=ob.nextLine();
  System.out.print("Enter the account no. : ");
  int accno=ob.nextInt();
  System.out.print("Enter the capital amount : ");
  int camt=ob.nextInt();
  int damt,wamt,n,ch;
  do
  {
   System.out.println("---Operations---");
   System.out.println("\n1.Deposit\n2.Withdraw\n3.View Balance");
   System.out.print("Enter your choice : ");
   n=ob.nextInt();
   switch(n)
   {
    case 1:
    System.out.print("Enter depositing amount : ");
    damt=ob.nextInt();
    camt=camt+damt;
    System.out.println("Amount Deposited");
    break;

    case 2:
    System.out.print("Enter withdrawing amount : ");
    wamt=ob.nextInt();
    try
    {
     if(camt<wamt)
       throw new MinBalExp();
     else
     {
      camt=camt-wamt;
      System.out.println("Amount withdrawn");
     }
    }
    catch(MinBalExp e)
    {
     System.out.println(e);
    }
    break;
   
    case 3:
    System.out.println("Available balance : "+camt);
    break;
    default:
     System.out.println("Invalid Operation");
   }
   System.out.println("Any operation? press 1");
   ch=ob.nextInt();
  }while(ch==1);
 }
} 