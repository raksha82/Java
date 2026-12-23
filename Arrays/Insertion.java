import java.util.Arrays;

class Insertion 
{

// Insertion at a Specific Index

 public static void main (String[] args)
 {
 
 int[] arr = {10 , 20 , 30 , 40 , 50} ;
 int position = 2;
 int value = 25;
 
 int[] arr2 = new int[arr.length+1];
 
 for (int i=0;i<position;i++)
 {
   
   arr2[i]=arr[i];
   
 }
 
 arr2[position]=value;
 
 for(int i=position+1;i<arr2.length;i++)
 {
    arr2[i]=arr[i-1];
 }
 
 System.out.println("Original Array :"+Arrays.toString(arr));
  System.out.println("After Insertion Array :"+Arrays.toString(arr2));
 
 

}

}
 
 
