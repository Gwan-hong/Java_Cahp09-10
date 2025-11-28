package School_Class;

class Inheritance01 {
    public int aa = 1;

}

class B extends Inheritance01 {
    private int bb = 2;
    public int bb() {
        return bb;
    }
}

class C extends B {
    int cc = 3;
}
