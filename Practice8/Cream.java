package Practice8;

class Cream extends BevDec {
    public Cream(Bev b) { super(b); }

    public String desc() { return b.desc() + ", Cream"; }
    public double cost() { return b.cost() + 40; }
}