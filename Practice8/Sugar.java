package Practice8;

class Sugar extends BevDec {
    public Sugar(Bev b) { super(b); }

    public String desc() { return b.desc() + ", Sugar"; }
    public double cost() { return b.cost() + 10; }
}