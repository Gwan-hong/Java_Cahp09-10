package School_Class;

class DB1 {
    public double d1;
    public DB1() {
        System.out.println("클래스 DB1의 묵시적 생성자 수행");
        d1 = 10 * 10;
    }
}

class DB2 extends DB1 {
    public double d2;
    public DB2() {
        System.out.println("클래스 DB2의 묵시적 생성자 수행");
        d2 = 10 * 10 * 10;
    }

    public DB2(double d) {
        System.out.println("클래스 DB2의 명시적 생성자 수행");
        d2 = d * d * d;
    }
}

class DB3 extends DB2 {
    public double d3;
    public DB3() {
        System.out.println("클래스 DB3의 묵시적 생성자 수행");
        d3 =10 * 10 * 10 * 10;
    }

    public DB3(double d) {
        System.out.println("클래스 DB3의 명시적(매개변수 1개) 생성자 수행");
        d3 = d * d * d * d;
    }
}

