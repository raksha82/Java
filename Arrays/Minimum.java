import java.util.Arrays;

class Minimum
{

  public static void main (String[] args)
  {
     int[] a={10 , 75 , 99 , 52 , 106 , 20};
     int min=Integer.MAX_VALUE;
     
     for(int i=0;i<a.length;i++)
     {
        if(a[i] < min)
        {
           min=a[i];
        }
     }
     System.out.println("Array:" +Arrays.toString(a));
     
     System.out.println("Minimum Element:"+min);
  }
}
