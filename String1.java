public class String1 {
     

    public static void main(String[] args) {
        
         
String text =  "Java is Funny Language";
StringBuilder sb = new StringBuilder();
for(int i = 0 ; i<text.length() ; i++){
    sb.append(text);
}
System.out.println(sb.toString());

    }
}
