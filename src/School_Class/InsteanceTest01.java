package School_Class;

public class InsteanceTest01 {
    public static void main(String[] args) {
        Rectangle06 r = new Rectangle06(10, 20);
        Cube c = new Cube(10, 20, 30);
        System.out.println("r이 Rectangle의 객체? :" + (r instanceof Rectangle06));
        System.out.println("r이 Cube의 객체? :" + (r instanceof Cube));
        System.out.println("c가 Rectangle의 객체? :" + (c instanceof Rectangle06));
        System.out.println("c가 Cube의 객체? :" + (c instanceof Cube));
        System.out.println("=========형 변환 이후==========");
        r = new Cube(20, 30, 40);
        System.out.println("형 변환 r이 Rectangle의 객체? :" + (r instanceof Rectangle06));
        System.out.println("형 변환 r이 Cube의 객체? :" + (r instanceof Cube));
        System.out.println("형 변환 c가 Rectangle의 객체? :" + (c instanceof Rectangle06));
        System.out.println("형 변환 c가 Cube의 객체? :" + (c instanceof Cube));
        System.out.println("================================================");
        System.out.println("c가 Object의 객체? :" + (c instanceof Object));
    }
}
