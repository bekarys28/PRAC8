package Hometask8;

class CsvD extends RepDec {
    public CsvD(Rep r) { super(r); }

    public String gen() {
        return r.gen() + " | CSV export";
    }
}