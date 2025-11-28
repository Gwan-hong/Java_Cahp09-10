package School_Class;

public class OverloadTest01 {
    public static void main(String[] args) {
        Overload ol = new Overload();
        int input[] = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            input[i] = Integer.parseInt(args[i]);

        }
        switch (args.length) {
            case 0:
                ol.calc();
                break;
            case 1:
                ol.calc(input[0]);
                break;
            case 2:
                ol.calc(input[0], input[1]);
                break;
            case 3:
                ol.calc(input[0], input[1], input[2]);
                break;
            default:
                System.out.println("인수의 개수가 많습니다.");
        }
    }
}
