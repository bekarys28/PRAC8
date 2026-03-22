package Hometask8;

class PdfD extends RepDec {
    public PdfD(Rep r) { super(r); }

    public String gen() {
        return r.gen() + " | PDF export";
    }
}