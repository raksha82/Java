import java.util.Arrays;
import java.util.Scanner;

class BinarySearch
{
  static Scanner sc=new Scanner (System.in);
  public static void main (String[] args)
  {
    int[] a={10 , 20 , 30 , 40 , 50 , 60};
    System.out.println("Array:"+Arrays.toString(a));
    System.out.println("Enter the element to search:");
    int search=sc.nextInt();
    int min =0 , max = a.length-1 , index=-1;
    while (min<=max)
    {
       int mid = (min+max)/2;
       if (a[mid] == search)
       {
         index=mid;
         break;
       }
       
       else if(a[mid] < search)
       {
          min = mid+1;
       }
       
       else
       {
          max=mid-1;
       }
    }
    
    if (index != -1)
    {
    System.out.println("Element found at "+index+" position");
    }
    
    else
    {
    System.out.println("Element not Found");
    }
  }
}

