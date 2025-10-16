 import java.util.Scanner;
public class code5 {
     
     public static void pattern(String x){
      char[][] res = new char[8][8];
  int  index = 0;
  for (int i = 0; i< res.length; i++){
    for(int j = 0 ; j <res[0].length ; j++){
        if(index < x.length()){
            res[i][ j] = x.charAt(index);
            index++;
        }
        else{
            res[i][j] = ' ';
        }
    }
  }


         System.out.println("the pattern is"); 


       
        for(int i = 0 ; i< res.length ; i++){
            for(int j = 0 ; j<res[0].length ; j++){
                System.out.println(res[i][j] +" ");
            }
            System.out.println();
        }
        

     }
     public static String input(){
        Scanner sc = new Scanner(System.in);
   System.out.println("enter the input");
   String obj =  sc.nextLine();
   return obj;
     }
    
     public static void main(String[] args){
        String obj = input();
        pattern(obj);
       
     }

} 


// ye galat hai lekin yana se humne char ke through string ke through mTRIX AUR GRID KA USE SIKHA HAI
//+ PONINT YE HAI KI ISMEIN HUMNE PARAMETER PASS KIYA HAI METHOD MEIN;
//