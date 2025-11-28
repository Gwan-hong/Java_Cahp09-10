package School_Class;

class Polydraw {
    public void pdraw(Figure1 f) {
            f.draw();
    }
}
public class PolyTest01 {
    public static void main(String[] args) {
        Polydraw p = new Polydraw();
        Figure1 fg1 = new Triangle01();
        Figure1 fg2 = new Rectangle01();
        Figure1 fg3 = new Oval01();
        fg1.draw();
        fg2.draw();
        fg3.draw();
    }
}
