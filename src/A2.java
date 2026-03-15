public class A2 {
    int x;
    String y;
    public A2() {
        System.out.println("con A1");
    }
    public A2(int x1) {
        System.out.println("con A2");
    }
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B extends A2 {
    public B() {
        System.out.println("con B");
    }
}
    class Test2 {
    public static void main(String[] args) {
        B  b = new B();
        b.abc();
    }
}


