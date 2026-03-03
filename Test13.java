class A{
    static int a;
    static{
        a=10;
        a++;
    }
}
class B{
 static int b;
 static{
    System.out.println(A.a);
    int a=45;
    b=++a+a++;
 }
}
class C{
    static int c;
    static{
        System.out.println(A.a);
        System.out.println(B.b);
        int c=30;
        System.out.println(c);
    }
}
    
public class Test13 {
   
    static{
        System.out.println(C.c);
       
    }
    public static void main(String[] args) {
        System.out.println(B.b);
        System.out.println(C.c);
    }
}
