  import  java.util.Scanner;
 public class code3 {
      
    public  static void isPalindrome(int arr[]){ 
     int start = 0;
     int end = arr.length -1;
     boolean isPalindrome = true;
     while(start < end){
        if(arr[start] != arr[end]){
            isPalindrome = false;
            break;
        } 
        start++;
        end--;
     }
     if(isPalindrome){
        System.out.println("it is palindrome");
     }else{
        System.out.println("this is not a palindrome");
     }
     }
         

    
 public static int[] testcases(){
 
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter thr Size of Array");
    int size = sc.nextInt();
    int[] arr = new int[size];
    System.out.println("Enter the numbers"); 
    for(int i = 0; i<size; i++){
        arr[i] = sc.nextInt();
        
    }
 
    for(int i = 0 ; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    } 
    System.out.println();
     return arr;
 }
 public static void main(String[] args) {
     int[] obj = testcases();
     
        isPalindrome(obj);
 }
}
