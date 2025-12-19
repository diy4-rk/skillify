class Cal
 {
   public static void main(String args[])
   {
    float a, b, sum, diff, pro ,quo, rem;
     if(args.length==2)
     {
      a=Float.parseFloat(args[0]);
      b=Float.parseFloat(args[1]);
      sum=a+b;
      diff=a-b;
      pro=a*b;
      quo=a/b;
      rem=a%b;
      System.out.println("Sum = "+sum);
      System.out.println("Difference = "+diff);
      System.out.println("Product = "+pro);
      System.out.println("quotient = "+quo);
      System.out.println("Remainder = "+rem);
     }
     else
     {
      System.out.println("Doesn't satisfy the condition");
     }
   }
 }