package Hometask8;

class SortD extends RepDec {
    public SortD(Rep r) { super(r); }

    public String gen() {
        return r.gen() + " | Sorted";
    }
}