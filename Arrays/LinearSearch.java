//LinearSearch.java

import java.util.Arrays;
import java.util.Scanner;


class LinearSearch
{
  static Scanner sc=new Scanner (System.in);
  public static void main (String[] args)
  {
    
    int[] a={45 , 85 , 20 , 40 ,105 , 68};
    System.out.println("Array:"+Arrays.toString(a));
    System.out.println("Enter the Element to search:");
    int search = sc.nextInt();
    int index=-1;
    
    for(int i=0;i<a.length;i++)
    {
      if(a[i]==search)
      {
         index=i;
         break;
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
