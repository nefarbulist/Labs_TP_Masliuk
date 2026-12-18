package lab2.objects;

import lab2.interfaces.Moveable;

public class MobileHouse extends Building implements Moveable {
    public MobileHouse(int id, String name, int x, int y, boolean built) {
        super(id, name, x, y, built);
    }

    @Override
    public void move(int x, int y) {
        if (isBuilt()) {
            this.x = x;
            this.y = y;
        }
    }
}
