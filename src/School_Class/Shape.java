package School_Class;

abstract class Shape {

        abstract void draw();
        abstract void computeArea(double a, double b);
    }
    class Rectangle1 extends Shape {
        void draw() {
            System.out.println("사각형을 그리는 기능");
        }

        void computeArea(double h, double v) {
            System.out.println("사각형의 넓이 : " + (h * v));
        }
    }
    class Triangle2 extends Shape {
        void draw() {
            System.out.println("삼각형을 그리는 기능");
        }
        void computeArea(double a, double h) {
            System.out.println("삼각형의 넓이 : " + (a * h / 2));
        }
    }


