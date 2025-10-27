package Inheritence;

public class Class2 extends Class1 {
    public void show() {
        System.out.println("This is Class2 extending Class1"); 
        display();
        
    }
    public static void main(String[] args) {
        Class2 obj = new Class2();
        obj.display();
        obj.show();
    }
}
