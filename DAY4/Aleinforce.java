package DAY4;

class Ben10 {
    void name() {
        System.out.println("Ben Tennyson");
    }
}

class Omnitrix extends Ben10 {
    void showOmnitrix() {
        System.out.println("Azmuth created Omnitrix");
    }
}

class HeatBlast extends Omnitrix {
    void alienPower() {
        System.out.println("Fires heat strokes");
    }
}

public  class AlienForce {
    public static void main(String[] args) {
        HeatBlast h = new HeatBlast();
        h.name();
        h.showOmnitrix();
        h.alienPower();
    }
}