class A{
    static int a,b;
    static{
        a=21;
        System.out.println(a);
        b=++a;
    }
}
public class Test11 {
    static int a;
    static{
        System.out.println(a);
    }
    public static void main(String[] args) {
        System.out.println(a);
        a=4;
        System.out.println(A.a);
        System.out.println(a);
    }
}
