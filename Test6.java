public class Test6 {
    static int a;
    static
    {
        System.out.println(a);
        a=test(32);
    }
    public static void main(String[] args) {
        System.out.println(a);
    }
    public static int test(int a)
    {
        System.out.println(a);
        return ++a-a++;
    }
}
