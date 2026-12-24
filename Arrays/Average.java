import java.util.Arrays;

class Average

{
  public static void main (String[] args)
  {
     int[] a={45 , 50 ,  70 , 20 , 56 , 90};
     int sum=0;
     
     for(int i=0;i<a.length;i++)
     {
        sum += a[i];
     }
     
     float average = sum / a.length;
     
     System.out.println();
     System.out.println("Array:"+Arrays.toString(a));
     System.out.println();
     System.out.println("Sum of Array:"+sum);
     System.out.println();
     System.out.println("Average of Array:"+average);
  }
}
