package School_Class;

public class InheritanceTest01 {
    public static void main(String[] args) {
        C objc = new C();
        System.out.println("objc객체의 객체 속성 변수 aa의 값은 " + objc.aa);
        System.out.println("objc객체의 객체 속성 변수 bb의 값은 " + objc.bb());
        //objc.bb에 접근하면 오류 발생
        System.out.println("objc객체의 객체 속성 변수 cc의 값은 " + objc.cc);

    }
}
