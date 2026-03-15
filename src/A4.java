public class A4 {
    int x;
    String y;
    public A4() {
        System.out.println("con A1");
    }
    public A4(int x1) {
        System.out.println("con A2");
    }
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B3 extends A4 {    public B3() {
    System.out.println("con B");
}
    public void abc() {
        System.out.println("abc at B");
    }
}

    class C extends A4 {
    public C() {
        System.out.println("con C");
    }
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}
    class Test4 {
    public static void main(String[] args) {
        B3  b = new B3();
        C c = new C();
        b.abc();
        c.abc();
        c.abc(5);
    }
}


