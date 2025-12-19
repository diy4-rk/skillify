import java.util.*;
public class Anagram
{
 public static void main(String args[])
  {
   Scanner ob=new Scanner(System.in);
   System.out.print("Enter string 1 : ");
   String s1=ob.nextLine();
   System.out.print("Enter string 2 : ");
   String s2=ob.nextLine();
   char str1[]=s1.toCharArray();
   char str2[]=s2.toCharArray();
   Arrays.sort(str1);
   Arrays.sort(str2);
   if(Arrays.equals(str1,str2))
   
    System.out.print("Anagram!");
    
   else
   
    System.out.print("Not Anagram!");

  }
} 
