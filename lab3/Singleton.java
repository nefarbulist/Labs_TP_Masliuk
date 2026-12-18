package lab3;

class Wallet {
    private static final Wallet wallet = new Wallet();
    private int coins;

    private Wallet() {}

    public static Wallet getInstance() {
        return wallet;
    }

    public void add(int amount) {
        coins += amount;
    }

    public int getCoins() {
        return coins;
    }
}
