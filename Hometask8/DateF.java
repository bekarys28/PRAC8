package Hometask8;

class DateF extends RepDec {
    public DateF(Rep r) { super(r); }

    public String gen() {
        return r.gen() + " | Date filtered";
    }
}