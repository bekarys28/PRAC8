package Hometask8;

class AdB implements Del {
    private ExtB b = new ExtB();

    public void deliver(String id) {
        b.send(id);
    }

    public String status(String id) {
        return b.check(id);
    }
}