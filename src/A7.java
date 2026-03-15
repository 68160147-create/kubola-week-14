public class A7 {
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B6 extends A7 {
    public void abc() {
        System.out.println("abc at B");
    }
}
    class C4 extends A7 {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}
    class MMM2 {
    public void ppp(A7 a) {
        System.out.println("yoohoo A");
    }
}
    class Test7 {
    public static void main(String[] args) {
        A7 a1 = new C4();
        A7 a2 = new B6();
        A7 a3 = new A7();
        MMM2 m = new MMM2();
        m.ppp(a2);
        m.ppp(a1);
        m.ppp(a3);
    }
}



