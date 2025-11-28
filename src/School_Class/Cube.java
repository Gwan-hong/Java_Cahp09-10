package School_Class;

class Cube extends Rectangle06 {
    public int depth;
    public Cube(int w, int h, int d) {
        super(w, h);
        depth = d;
    }
    public int computeCubeArea() {
        return super.computeRectangleArea() * depth;
    }


}
