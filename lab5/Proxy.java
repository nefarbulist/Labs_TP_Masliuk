package lab5;

interface MapView {
    void show();
}

class WorldMap implements MapView {
    WorldMap() {
        System.out.println("Загрузка карты...");
    }

    public void show() {
        System.out.println("Лес — мост — башня");
    }
}

class MapProxy implements MapView {
    private WorldMap map;

    public void show() {
        if (map == null)
            map = new WorldMap();
        map.show();
    }
}
