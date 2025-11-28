package School_Class;

public class InheritanceTest03 {
    public static void main(String[] args) {
        System.out.println("클래스 메소드 Inheritance03.cc 값 : " + Inheritance03.cc());
        System.out.println("클래스 변수 Inheritance03.y 값 : " + Inheritance03.y);
        System.out.println("클래스 변수 Inheritance03.z 값 : " + Inheritance03.z);
        System.out.println("클래스 변수 C2.x 값 : " + C2.x);
        System.out.println("클래스 변수 C2.y 값 : " + C2.y);
        System.out.println("클래스 변수 C2.z 값 : " + C2.z);
        System.out.println("클래스 변수 C2.z 값 : " + C2.z);
        System.out.println("클래스 변수 C2.cc() 값 : " + C2.cc());
        C2.x = "처음 시작하는 자바";
        C2.y = 200;
        Inheritance03.z = 300; //C2.z = 300; 도 가능
        System.out.println("클래스 변수 C2.x 값 : " + C2.x);
        System.out.println("클래스 변수 C2.y 값 : " + C2.y);
        System.out.println("클래스 변수 C2.z 값 : " + C2.z);
    }
}
