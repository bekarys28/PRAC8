package Hometask8;

public class MainH {
    public static void main(String[] args) {

        Rep r = new SalesRep();
        r = new DateF(r);
        r = new SortD(r);
        r = new CsvD(r);

        System.out.println(r.gen());

        Del d1 = Fac.get("int");
        d1.deliver("101");
        System.out.println(d1.status("101"));

        Del d2 = Fac.get("a");
        d2.deliver("202");
        System.out.println(d2.status("202"));

        Del d3 = Fac.get("b");
        d3.deliver("303");
        System.out.println(d3.status("303"));
    }
}