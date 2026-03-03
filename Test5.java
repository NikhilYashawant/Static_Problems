public class Test5 {
    static int a;
    static
    {
        System.out.println(a);
        a=50;
    }
    public static void main(String[] args) {
        System.out.println(a);
        a=a+40;
        System.out.println(a);
    }
    static
    {
        System.out.println(a);
        a++;
    }
}
