package lab2.objects;

import lab2.interfaces.Attacker;

public class Fort extends Building implements Attacker {
    private float dmg;

    public Fort(int id, String name, int x, int y, boolean built, float dmg) {
        super(id, name, x, y, built);
        this.dmg = dmg;
    }

    @Override
    public void attack(Unit unit) {
        if (isBuilt() && unit.isAlive())
            unit.receiveDamage(dmg);
    }
}
