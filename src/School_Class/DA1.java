package School_Class;

class DA1 {
    public double d1;
    public DA1() {
        System.out.println("클래스 DA1의 묵시적 생성자 수행");
        d1 = 10 * 10;
    }
}

class DA2 extends DA1 {
    public double d2;
    public DA2() {
        System.out.println("클래스 DA2의 묵시적 생성자 수행");
        d2 = 10 * 10 * 10;
    }
}

class DA3 extends DA2 {
    public double d3;
    public DA3() {
        System.out.println("클래스 DA3의 묵시적 생성자 수행");
        d3 = 10 * 10 * 10 * 10;
    }
}