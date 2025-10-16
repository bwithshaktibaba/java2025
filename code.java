
import java.util.Scanner;
public class code {
     
 public void b(){ 


 }
 
 public static void main(String[] args){
   Scanner  sc = new Scanner(System.in);
   
   System.out.println("Enter the size of array"); 
   int size  = sc.nextInt();
   
   int[] arr = new int[size]; 

   System.out.println("Enter the numbers"); 
   for(int i = 0 ; i<size ; i++){
   arr[i] = sc.nextInt();
   }

   System.out.println("numbers are");
   for(int i = 0 ; i<arr.length ; i++){
   System.out.print(arr[i] 
   + " ");
   }


 }
}
 

//