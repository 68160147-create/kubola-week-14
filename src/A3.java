public class A3 {
    int x;
    String y;
    public A3() {
        System.out.println("con A1");
    }
    public A3(int x1) {
        System.out.println("con A2");
    }
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B2 extends A3 {
    public B2() {
        System.out.println("con B");
    }
    public void abc() {
        System.out.println("abc at B");
    }
}
    class Test3 {
    public static void main(String[] args) {
        B2  b = new B2();
        b.abc();
    }
}

