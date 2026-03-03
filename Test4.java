public class Test4 {
    static int a;
    static
    {
        System.out.println(a);
        a=30;
    }
    public static void main(String[] args) {
        System.out.println(a);
        a=20;
        System.out.println(a);
    }
}
