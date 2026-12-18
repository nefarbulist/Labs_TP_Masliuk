package lab3;

public class Lab3 {
    public static void main(String[] args) {
        WorldFactory forest = new Forest();
        WorldFactory cave = new Dungeon();

        Level start = new Level.Builder("Поляна", forest.createBlock())
                .coins(2).build();

        Level trail = new Level.Builder("Тропа", forest.createBlock())
                .nest(forest.createNest())
                .coins(5).build();

        Level tunnel = new Level.Builder("Под мостом", cave.createBlock())
                .nest(cave.createNest())
                .coins(3).build();

        start.play();
        trail.play();
        tunnel.play();
    }
}
