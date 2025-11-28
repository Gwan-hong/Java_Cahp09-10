package School_Class;

class Ola {
    public void show(String str) {
        System.out.println("상위 클래스의 메소드 show(String str)수행 " + str);

    }
}

class Olb extends Ola {
    public void show() {
        System.out.println("하위 클래스의 메소드 show() 수행");

    }
}
