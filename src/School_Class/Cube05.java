package School_Class;

class Cube05 extends Rectangle05 {
    public int depth;
    public Cube05(int w, int h, int d) {
        super(w, h);
        depth = d;
    }
    public int computeCubeArea() {
        return super.computeRectangleArea() * depth;
    }
}

