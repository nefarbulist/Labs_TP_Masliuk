package lab5;

class OldEngine {
    void draw(int px, int py) {
        System.out.println("Пиксели (" + px + ", " + py + ")");
    }
}

class EngineAdapter implements Engine {
    private OldEngine old;
    private int size;

    EngineAdapter(OldEngine old, int size) {
        this.old = old;
        this.size = size;
    }

    public void move(int x, int y) {
        old.draw(x * size, y * size);
    }
}
