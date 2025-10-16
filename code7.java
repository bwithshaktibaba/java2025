import java.util.Scanner;
public class code7 {
    public static void armstrong( int x){  
        int original = x; //iska importance hao chcek karne ke wasste
        int sum = 0;
        while( x>0){
        int   digit = x%10;
        sum = digit*digit*digit  + sum  ;
          x = x/10;
        }
        if (sum == original){
            System.out.println("it is armstrong number");
        }else{
            System.out.println("not a armstrong number");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num =  sc.nextInt();
        armstrong(num);
    }
}
