// Linear search

import java.util.Scanner;
import java.util.Arrays;


class LinearSearch
{

static Scanner sc= new Scanner (System.in);
public static void main (String[] args)
{

int[] a={10,40 , 69 , 33 , 12 , 109 };

System.out.println("Array Elements :"+Arrays.toString(a));

System.out.println("Enter the element to search in the array ");
int element = sc.nextInt();

boolean found = false;

for(int i=0;i<a.length;i++)
{
  if(a[i] == element)
     {
          found=true;
          System.out.println("Element found at "+i+" index");
          break;
     }
}


if(!found)
{
     System.out.println("Element not found");
}
}
}