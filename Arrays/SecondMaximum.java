import java.util.Arrays;

class SecondMaximum
{

  public static void main (String[] args)
  {
     int[] a={10 , 75 , 99 , 52 , 106 , 20};
     int max=Integer.MIN_VALUE , s_max = Integer.MIN_VALUE;
     
     for(int i=0;i<a.length;i++)
     {
        if(a[i] >max)
        {
           s_max=max;
           max=a[i];
        }
        
        else
        {
          if(a[i] >s_max && a[i] != max)
          {
             s_max=a[i];
          }
        }
     }
     System.out.println();
     System.out.println("Array:" +Arrays.toString(a));
     System.out.println();
     System.out.println("Maximum Element:"+max);
     System.out.println();
     System.out.println("Second Maximum Element:"+s_max);
  }
}
