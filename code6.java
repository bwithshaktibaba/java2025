import java.util.Scanner;
public class code6 {
   
    public static boolean digitextractor(int x){
        int product =1;
        int sum = 0;
        while(x>0){
        int digit = x%10;
        product = product*digit;
        sum = sum+digit;
        x = x/10;
        }
       System.out.println(product);
        System.out.println(sum);
        
        return product == sum;

    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
           digitextractor(num); 
    

    }
}
