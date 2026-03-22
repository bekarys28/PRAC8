package Practice8;

abstract class BevDec implements Bev {
    protected Bev b;

    public BevDec(Bev b) {
        this.b = b;
    }
}