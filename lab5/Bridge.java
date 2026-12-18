package lab5;

interface Engine {
    void move(int x, int y);
}

class GridEngine implements Engine {
    public void move(int x, int y) {
        System.out.println("Клетка (" + x + ", " + y + ")");
    }
}

abstract class Transport {
    protected Engine engine;

    Transport(Engine engine) {
        this.engine = engine;
    }

    abstract void travel(int x, int y);
}

class Cart extends Transport {
    Cart(Engine engine) {
        super(engine);
    }

    void travel(int x, int y) {
        System.out.print("Тележка. ");
        engine.move(x, y);
    }
}

class Balloon extends Transport {
    Balloon(Engine engine) {
        super(engine);
    }

    void travel(int x, int y) {
        System.out.print("Воздушный шар над дорогой. ");
        engine.move(x, y - 1);
    }
}
