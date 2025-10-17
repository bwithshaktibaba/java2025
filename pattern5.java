import java.util.Scanner;
public class pattern5 { 
   public  static void main(String[] args){
    System.out.println("enter number of rows");
    Scanner sc = new Scanner(System.in);
    int row = sc.nextInt();
    for(int i = 1; i<=row ; i++){
        for(int j = 1 ; j<=row -i +1; j++){
            System.out.print("*");
        }
        //for( int j = 1 ; j<=row ; j++){
          //System.out.print("*");
        //}
        
        System.out.println();
    }

   }    
}
