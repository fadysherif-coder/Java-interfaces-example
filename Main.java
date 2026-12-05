interface fly {
    void fly();
}

interface swim {
    void swim();
}

class Duck implements fly, swim {
    @Override
    public void fly() {
        System.out.println("Duck fly");
    }

    @Override
    public void swim() {
        System.out.println("Duck swim");
    }
}

class Airplane implements fly {
    @Override
    public void fly() {
        System.out.println("Airplane fly");
    }
}

class Drone implements fly {
    @Override
    public void fly() {
        System.out.println("Drone fly");
    }
}

public class Main {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.fly();
        d.swim();

        Airplane a = new Airplane();
        a.fly();

        Drone d2 = new Drone();
        d2.fly();
    }
}
