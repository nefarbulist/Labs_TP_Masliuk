package lab2;

import lab2.objects.*;
import lab2.interfaces.Attacker;

public class Lab2 {
    public static void main(String[] args) {
        Archer archer = new Archer(1, "Рыжик", 1, 2, 50, 15);
        Fort fort = new Fort(2, "Башня", 4, 3, true, 30);
        MobileHouse house = new MobileHouse(3, "Дом-гриб", 0, 2, true);
        Unit bug = new Unit(4, "Жук", 5, 2, 40);

        archer.move(3, 2);
        Attacker[] guards = {archer, fort};
        System.out.println(bug.getName() + " на мосту. HP " + bug.getHp());

        for (Attacker guard : guards) {
            guard.attack(bug);
            System.out.println("После удара осталось " + bug.getHp() + " HP");
            if (!bug.isAlive())
                break;
        }

        if (!bug.isAlive())
            house.move(bug.getX() + 1, bug.getY());

        System.out.println(house.getName() + " (" + house.getX() + ", " + house.getY() + ")");
    }
}
