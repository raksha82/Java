import java.util.Scanner;
import java.util.Arrays;

class BinarySearch
{

static Scanner sc= new Scanner (System.in);
public static void main (String[] args)
{

int[] a={11 , 33 , 47 , 53 , 77 , 91 , 110 , 276};

System.out.println("Array Elements :"+Arrays.toString(a));

System.out.println("Enter the element to search in the array ");
int element = sc.nextInt();

int start = 0;
int end = a.length-1;

boolean found=false;

while(start <= end)
{
  int mid = (start + end ) /2;

  if(a[mid] == element)
    {
        found=true;
          System.out.println("Element found at "+mid+" index");
          break;
    }

  else if(element > a[mid])
   {
      start = mid+1;
   }

   else

   {
        end =mid-1;
    }
}


if(!found)
{
     System.out.println("Element not found");
}

  

  
}

}