import java.util.Scanner;
public class max2 { 

    public static int max_in_digit(int num) {
        int max_digit = Integer.MIN_VALUE; 
        while (num > 0) {
            int digit = num % 10;
            if (digit > max_digit) {
                max_digit = digit;
            }
            num = num / 10;
        }
        return max_digit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();  
        int result = max_in_digit(number);
        System.out.println("The maximum digit in the number is: " + result);
    }
    
}
