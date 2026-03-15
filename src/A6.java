public class A6 {
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B5 extends A {
    public void abc() {
        System.out.println("abc at B");
    }
}
    class C3 extends A {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}
    class MMM {
    public void ppp(B5 b) {
        System.out.println("yoohoo B");
    }
    public void ppp(C3 c) {
        System.out.println("yoohoo C");
    }
}
    class Test6 {
    public static void main(String[] args) {
        B5 b1 = new B5();
        C3 c1 = new C3();
        MMM m = new MMM();
        m.ppp(c1);
        m.ppp(b1);
    }
}




