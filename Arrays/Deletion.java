//Deletion.java
import java.util.Arrays;
class Deletion
{
  public static void main (String[] args)
  {
    int[] arr = {10 , 20 , 30 , 40 ,50};
    System.out.println("Array:"+Arrays.toString(arr));
    System.out.println();
    int position=2;
    for(int i=position;i<arr.length-1;i++)
    {
       arr[i]=arr[i+1];
    }
    
    int new_size = arr.length-1;
    
    System.out.println("After Deletion :"+Arrays.toString(Arrays.copyOf(arr,new_size)));
  }
}

