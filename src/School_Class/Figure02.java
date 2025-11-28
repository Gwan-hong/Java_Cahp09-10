package School_Class;

abstract class Figure02 {

    abstract void draw();

    class Triangle10 extends Figure02 {
        public void draw() {
            System.out.println("다형성 : 삼각형을 그린다");
        }
    }

    class Rectangle10 extends Figure02 {
        public void draw() {
            System.out.println("다형성 : 사각형을 그린다");
        }
    }

    class Oval10 extends Figure02 {
        public void draw() {
            System.out.println("다형성 : 타원형을 그린다");
        }
    }

    class Polydraw {
        public void pdraw(Figure02 f) {
            f.draw();
        }
   /*
   public void pdraw(Triangle2 t) {
      t.draw();
   }
   public void pdraw(Rectangle2 r) {
      r.draw();
   }
   public void pdraw(Oval2 o) {
      o.draw();
   }
   */
    }

}
