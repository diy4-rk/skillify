import java.util.*;
class array
 {
  public static void main(String args[])
  {
   int i,m,j,tmp;
    Scanner ob=new Scanner(System..in);
    System.out.print("Enter the size of the array : ");
    m=ob.nextInt();
    
    if(m<10)
    {
     System.out.println("Enter atleast 10 numbers");
     return;
     }
    else
   {
    System.out.print("Enter the elements of the array : ");
    int ar[]=new int(m);
    for(i=0;i<m;i++)
    {
     ar[i]=ob.nextInt();
    }
    for(i=0;i<m;i++)
    {
     for(j=0;j<m-i;j++)
     {
      
    