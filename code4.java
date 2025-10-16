import java.util.Scanner;
public class code4 {
      
 
    public static int number(int x){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
       int obj = sc.nextInt();
       return obj;
    }
    public static boolean isPalindrome(int num){
        int og = num;
        int rev = 0;
         while(num>0){
            int digit = num%10;
             rev  = rev*10 + digit;
             num = num/10;
         }
         return og == rev;
    }

    public static void main(String[] args){
        int num = number(121);
        System.out.println(isPalindrome(num));
    }

} 

