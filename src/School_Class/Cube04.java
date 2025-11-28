package School_Class;

class Cube04 extends Rectangle04 {
    public int depth;
    public Cube04(int w, int h, int d) {
        super(w, h);
        depth = d;
    }
    public int computeCubeArea() {
        return super.computeRectangleArea() * depth;
    }
}
