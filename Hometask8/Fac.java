package Hometask8;

class Fac {
    public static Del get(String t) {
        if (t.equals("int")) return new IntDel();
        if (t.equals("a")) return new AdA();
        if (t.equals("b")) return new AdB();
        return null;
    }
}