package lab3;

interface Enemy {
    String name();
}

class Beetle implements Enemy {
    public String name() { return "жук"; }
}

class Bat implements Enemy {
    public String name() { return "летучая мышь"; }
}

abstract class Nest {
    abstract Enemy createEnemy();

    void spawn() {
        Enemy enemy = createEnemy();
        System.out.println("Из гнезда вылетает " + enemy.name());
    }
}

class Stump extends Nest {
    Enemy createEnemy() { return new Beetle(); }
}

class Cave extends Nest {
    Enemy createEnemy() { return new Bat(); }
}
