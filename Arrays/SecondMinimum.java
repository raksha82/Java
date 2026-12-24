import java.util.Arrays;

class SecondMinimum
{

  public static void main (String[] args)
  {
     int[] a={10 , 75 , 99 , 52 , 106 , 20};
     int min=Integer.MAX_VALUE , s_min = Integer.MAX_VALUE;
     
     for(int i=0;i<a.length;i++)
     {
        if(a[i] <min)
        {
           s_min=min;
           min=a[i];
        }
        
        else
        {
          if(a[i] < s_min && a[i] != min)
          {
             s_min=a[i];
          }
        }
     }
     System.out.println();
     System.out.println("Array:" +Arrays.toString(a));
     System.out.println();
     System.out.println("Minimum Element:"+min);
     System.out.println();
     System.out.println("Second Minimum Element:"+s_min);
  }
}
