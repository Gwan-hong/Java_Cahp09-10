package School_Class;

abstract class Figure1 {
    abstract void draw();
}

class Triangle01 extends Figure1 {
    public void draw() {
        System.out.println("다형성 :삼각형을 그린다");

    }
}

class Rectangle01 extends Figure1 {
    public void draw() {
        System.out.println("다형성 :사각형을 그린다");

    }
}

class Oval01 extends Figure1 {
    public void draw() {
        System.out.println("다형성 : 타원형을 그린다");

    }
}


