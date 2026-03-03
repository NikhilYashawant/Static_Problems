public class Test7 {
    static int a;  //static variable
    public static void main(String[] args) {
        int a=10;   //local variable  local>static
        System.out.println(a);
        System.out.println(Test7.a);  //we can access static variable with className
    }
}
