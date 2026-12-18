package lab5;

public class Lab5 {
    public static void main(String[] args) {
        MapView map = new MapProxy();
        map.show();

        Engine grid = new GridEngine();
        Transport cart = new Cart(grid);
        Transport balloon = new Balloon(grid);
        cart.travel(3, 2);
        balloon.travel(3, 2);

        // В старом движке одна клетка занимает 32 пикселя
        map.show();
        Engine old = new EngineAdapter(new OldEngine(), 32);
        Transport wagon = new Cart(old);
        wagon.travel(3, 2);
    }
}
