public class A5 {
    int x;
    String y;
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B4 extends A5 {
    public void abc() {
        System.out.println("abc at B");
    }
}

    class C2 extends A5 {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}

    class Test5 {
    public static void main(String[] args) {
        B4 b = new B4();
        C2 c = new C2();
        A5 a1 = new A5();
        A5 a2 = new B4();
        A5 a3 = new C2();
        b.abc();
        c.abc();
        c.abc(5);
        a1.abc();
        a2.abc();
        a3.abc();
    }
}





