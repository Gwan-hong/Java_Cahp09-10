package School_Class;

public class MultiDiv extends  PlusMinus{
    int gop;
    double nanum;

    public String multi(int x, int y) {
        gop = x * y;
        return " 두 수의 곱은 " + gop;
    }

    public String div(int x, int y) {
        nanum = (double) x / y;
        return " 두 수의 나눈 값은 " + nanum;
    }
}

