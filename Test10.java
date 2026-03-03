class A{
    static int a;
    static{
        a=21;
        System.out.println(a);
    }
}
public class Test10 {
    static int a;
    public static void main(String[] args) {
        System.out.println(a);
        a=54;
        System.out.println(A.a);
        System.out.println(a);
    }
}
