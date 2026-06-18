interface Controllable {
    void turnOn();
}

class Light implements Controllable {
    @Override
    public void turnOn() {
        System.out.println("light is turn on");
    }
}

class Fan implements Controllable {
    @Override

    public void turnOn() {
        System.out.println("Fan is turn on");
    }
}

class AirConditioner implements Controllable {
    @Override
    public void turnOn() {
        System.out.println("AirConditioner is turn on");
    }
}

public class Smart {
    public static void main(String[] args) {
        Controllable d1 = new Light();
        Controllable d2 = new Fan();
        Controllable d3 = new AirConditioner();

        d1.turnOn();
        d2.turnOn();
        d3.turnOn();
    }
}