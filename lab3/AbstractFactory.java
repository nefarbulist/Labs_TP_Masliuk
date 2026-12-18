package lab3;

interface Block {
    String surface();
}

class Grass implements Block {
    public String surface() { return "трава"; }
}

class Stone implements Block {
    public String surface() { return "камень"; }
}

interface WorldFactory {
    Block createBlock();
    Nest createNest();
}

class Forest implements WorldFactory {
    public Block createBlock() { return new Grass(); }
    public Nest createNest() { return new Stump(); }
}

class Dungeon implements WorldFactory {
    public Block createBlock() { return new Stone(); }
    public Nest createNest() { return new Cave(); }
}
