package First_Java;

public class OperatorAdd {
    public static void main(String[] args) {

        int a = 1;
        int b = 0;

        b = ++a;
        System.out.println("a = " + a + ", b = " + b);

        a = 1;
        b = 0;

        b = a++;
        System.out.println("a = " + a + ", b = " + b);

    }
}
