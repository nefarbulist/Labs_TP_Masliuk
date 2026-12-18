package lab2.objects;

public class Unit extends GameObject {
    private float hp;

    public Unit(int id, String name, int x, int y, float hp) {
        super(id, name, x, y);
        this.hp = Math.max(0, hp);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public float getHp() {
        return hp;
    }

    public void receiveDamage(float damage) {
        if (damage > 0)
            hp = Math.max(0, hp - damage);
    }
}
