import java.util.Arrays;

class Maximum
{

  public static void main (String[] args)
  {
     int[] a={10 , 75 , 99 , 52 , 106 , 20};
     int max=Integer.MIN_VALUE;
     
     for(int i=0;i<a.length;i++)
     {
        if(a[i] >max)
        {
           max=a[i];
        }
     }
     System.out.println("Array:" +Arrays.toString(a));
     
     System.out.println("Maximum Element:"+max);
  }
}
