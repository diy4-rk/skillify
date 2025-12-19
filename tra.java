import java.util.*;
class tra
{
 public static void main(String args[])
 {
  Scanner ob=new Scanner(System.in);
  System.out.println("Enter the no.of rows:");
  int row=ob.nextInt();
  System.out.println("Enter the no. of coulumns:");
  int col=ob.nextInt();
  int[][] matrix=new int[row][col];
  System.out.println("Enter the elements:");
  for(int i=0;i<row;i++)
   {
    for(int j=0;j<col;j++)
    {
     matrix[i][j]=ob.nextInt();
    }
   }
  System.out.println("The matrix is:");
  for(int i=0;i<row;i++)
  {
   for(int j=0;j<col;j++)
   {
    System.out.print(matrix[i][j]+" ");
    }
    System.out.println();

   }
  if(row==col)
  {
   int trace=0;
   for(int i=0;i<row;i++)
   {
    trace+=matrix[i][i];
    }
   System.out.println("Trace= "+trace);
  }
  else
 {
   System.out.println("It is not a square matrix");
  }
  int trans[][]=new int[col][row];
  for(int i=0;i<row;i++)
  {
   for(int j=0;j<col;j++)
   {
    trans[j][i]=matrix[i][j];
   }
  }
 System.out.println("Transpose of the matrix is: ");
 for(int i=0;i<col;i++)
 {
  for(int j=0;j<row;j++)
  {
   System.out.print(trans[i][j]+" ");
   }
   System.out.println();
  }
 }
}