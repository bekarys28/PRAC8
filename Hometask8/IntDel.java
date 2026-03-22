package Hometask8;

class IntDel implements Del {
    public void deliver(String id) {
        System.out.println("Internal delivery: " + id);
    }

    public String status(String id) {
        return "Internal status for " + id;
    }
}