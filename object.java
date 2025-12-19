class object
{
 static int count=0;
 object()
 {
  System.out.println("Created new object");
  count=count+1;
 }
 public static void main(String args[])
 {
  object t1=new object();
  object t2=new object();
  System.out.println("The count is : "+count);
 }
}