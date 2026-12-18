package lab3;

class Level {
    private final String name;
    private final Block floor;
    private final Nest nest;
    private final int coins;

    private Level(Builder b) {
        name = b.name;
        floor = b.floor;
        nest = b.nest;
        coins = b.coins;
    }

    void play() {
        System.out.println(name + " (" + floor.surface() + ")");
        if (nest != null)
            nest.spawn();

        Wallet wallet = Wallet.getInstance();
        wallet.add(coins);
        System.out.println("Собрано " + coins + ", всего " + wallet.getCoins());
    }

    static class Builder {
        private String name;
        private Block floor;
        private Nest nest;
        private int coins;

        Builder(String name, Block floor) {
            this.name = name;
            this.floor = floor;
        }

        Builder nest(Nest nest) {
            this.nest = nest;
            return this;
        }

        Builder coins(int count) {
            if (count < 0)
                throw new IllegalArgumentException("Число монет меньше нуля");
            coins = count;
            return this;
        }

        Level build() {
            return new Level(this);
        }
    }
}
