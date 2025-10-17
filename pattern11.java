import java.util.Scanner;
<<<<<<< HEAD
public class pattern {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
     // System.out.println("Enter the number of rows");
      //int obj = sc.nextInt();
        int n = 5;
        for(int i = 1 ; i<=n ; i++){
            for(int j = 1 ; j<=i ; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
=======
public class pattern{
    public static void main(String[] args) {
        System.out.println("enter the number of  rows and columns");
         Scanner sc = new Scanner(System.in);
         int row = sc.nextInt();
          
          
  for(int i = 1 ; i<= row ; i++){
    for(int j = 1; j<= row ; j++){
        System.out.print(" *");
        }
          System.out.println();
  }
  sc.close();
        
    }
}
>>>>>>> ce3f03e (second commot)
