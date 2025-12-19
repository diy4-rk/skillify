import java.util.*
class student
{
 String name;
 int roll_no;
 void readdata()
 {
  Scanner ob=new Scanner(System.in);
  System.out.print("Enter student name : ");
  name=ob.nextLine();
  System.out.print("Enter roll no: ");
  roll_no=ob.nextInt();
 }
 void display()
 {
 System.out.println("Student name : "+name);
 System.out.println("Roll no : "+roll_no);
 }
}
void printoo(){
    System.out.println("Helloooo");
}

class mark extends student
{
 double avg;
 int total;
 int a[]=new int[5];
 void read()
 {
  total=0;
  readdata();
  System.out.print("Enter marks : ");
  for(int i=0;int i<5;int i++)
  {
   a[i]=ob.nextInt();
   total=total+a[i];
   }
   avg=total/5;
  }
 void show()
 {
  display();
  System.out.println("Total = "+total);
  System.out.print("Average = "+avg);
 }
}
class markdetails
{
 public static void main(String args[])
 {
  mark m=new mark();
  m.read();
  m.show();
 }
}