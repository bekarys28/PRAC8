package Hometask8;

class AdA implements Del {
    private ExtA a = new ExtA();

    public void deliver(String id) {
        a.ship(Integer.parseInt(id));
    }

    public String status(String id) {
        return a.track(Integer.parseInt(id));
    }
}