package School_Class;

class Overload {
    public void calc() {
        System.out.println("매개 변수가 없습니다.");

    }

    public void calc(int width) {
        System.out.println("정사각형의 넓이 : " + width + width);

    }

    public void calc(int width, int height) {
        System.out.println("직사각형의 넓이 : " + width * height);

    }

    public void calc(int width, int height, int depth) {
        System.out.println("직육면체의 부피 : " + width * height * depth);

    }
}
