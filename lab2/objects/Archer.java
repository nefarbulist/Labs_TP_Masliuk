package lab2.objects;

import lab2.interfaces.Attacker;
import lab2.interfaces.Moveable;

public class Archer extends Unit implements Attacker, Moveable {
    private float dmg;

    public Archer(int id, String name, int x, int y, float hp, float dmg) {
        super(id, name, x, y, hp);
        this.dmg = dmg;
    }

    @Override
    public void attack(Unit unit) {
        if (isAlive() && unit.isAlive())
            unit.receiveDamage(dmg);
    }

    @Override
    public void move(int x, int y) {
        if (isAlive()) {
            this.x = x;
            this.y = y;
        }
    }
}
