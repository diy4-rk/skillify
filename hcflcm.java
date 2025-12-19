import java.util.*;
class hcflcm
 {
  public static void main(String args[])
   {
    Scanner ob=new Scanner(System.in);
    System.out.println("Enter two numbers : ");
    int n1=ob.nextInt();
    int n2=ob.nextInt();
    int a=n1;
    int b=n2;
     while(b!=0)
     {
      int temp=b;
      b=a%b;
      a=temp;
     }
    int hcf=a;
    int lcm=(n1*n2)/hcf;
     System.out.println("HCF of "+n1+"and "+n2+"= "+hcf);
     System.out.println("LCM of "+n1+"and "+n2+"= "+lcm);
    }
  }
