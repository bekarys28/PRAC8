package Practice8;

class StripeAd implements Pay {
    private Stripe s = new Stripe();

    public void pay(double a) {
        s.make(a);
    }
}