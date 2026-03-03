class A{
    static int a,b;
    static{
        a=10;
        b=a++;
    }
    static{
        b=++a;
    }
}
public class Test12 {
    static int a;
    static{
        System.out.println(a);
        a=A.b;
    }
    public static void main(String[] args) {
        System.out.println(a);
        a=4;
        System.out.println(A.a);
        System.out.println(a);
    }
}
