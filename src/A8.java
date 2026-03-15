public class A8 {
    public void abc() {
        System.out.println("abc at A");
    }
}
    class B7 extends A8 {
    public void abc() {
        System.out.println("abc at B");
    }
}
    class C5 extends A8 {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}
    class MMM3 {
    public void ppp(A8 a) {
        if (a instanceof B7)
            System.out.println("yoohoo B");
        else
            if (a instanceof C5)
                System.out.println("yoohoo C");
            else
                if (a instanceof A8)
                    System.out.println("yoohoo A");
    }
}
    class Test8 {
    public static void main(String[] args) {
        A8 a1 = new C5();
        A8 a2 = new B7();
        A8 a3 = new A8();
        MMM3 m = new MMM3();
        m.ppp(a2);
        m.ppp(a1);
        m.ppp(a3);
    }
}



