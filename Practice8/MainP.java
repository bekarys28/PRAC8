package Practice8;

public class MainP {
    public static void main(String[] args) {

        Bev b = new Espresso();
        b = new Milk(b);
        b = new Sugar(b);

        System.out.println(b.desc());
        System.out.println("Cost: " + b.cost());

        Pay p1 = new PayPal();
        p1.pay(500);

        Pay p2 = new StripeAd();
        p2.pay(700);
    }
}