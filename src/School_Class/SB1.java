package School_Class;

public class SB1 {
    public int x = 500;
    public int y = 1000;
}

class SB2 extends SB1 {
    public String x = "처음 시작하는 자바";
    public String xx = x + super.x;
    public String yy = "" + y + super.y;
}
