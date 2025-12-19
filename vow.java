import java.util.*;
public class vow
{
 public static void main(String args[])
  {
   Scanner ob=new Scanner(System.in);
   System.out.print("Enter a string : ");
   String str=ob.nextLine();
   String rep_str=str.replaceAll("[aeiouAEIOU]","_");
   System.out.print("Replaced string : "+rep_str);
  }
}