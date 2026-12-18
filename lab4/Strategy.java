package lab4;

interface Price {
    int cost(int base);
}

class Regular implements Price {
    public int cost(int base) {
        return base;
    }
}

class Student implements Price {
    public int cost(int base) {
        return base / 2;
    }
}
