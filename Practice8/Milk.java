package Practice8;

class Milk extends BevDec {
    public Milk(Bev b) { super(b); }

    public String desc() { return b.desc() + ", Milk"; }
    public double cost() { return b.cost() + 30; }
}