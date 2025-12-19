import java.util.*;
class Mergedarray
{
 public static void main(String args[])
 {
  int n1,n2;
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter the size of first array : ");
  n1=ob.nextInt();
  System.out.print("Enter the elements of first array : ");
  int a1[]=new int[n1];
  for(int i=0;i<n1;i++)
  {
   a1[i]=ob.nextInt();
   }
  System.out.print("Enter the size of second array : ");
  n2=ob.nextInt();
  System.out.print("Enter the elements of second array : ");
  int a2[]=new int[n2];
 for(int i=0;i<n2;i++)
  {
   a2[i]=ob.nextInt();
   }
  System.out.print("Merged array is : ");
   int merge[]=new int[n1+n2];
   for(int i=0;i<n1;i++)
   {
     merge[i]=a1[i];
    }
   for(int i=0;i<n2;i++)
   {
    merge[i+n2]=a2[i];
    }
    for(int i=0;i<n1+n2;i++)
    {
     System.out.print(merge[i]+" ");
    }
  }
 }