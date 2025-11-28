package School_Class;

public class FourRulesTest01 {
    public static void main(String[] args) {
        String splus, sminus, smultiple, sdiv;
        MultiDiv ob1 = new MultiDiv();
        splus = ob1.plus(50, 30);
        sminus = ob1.minus(50, 30);
        smultiple = ob1.multi(50, 30);
        sdiv = ob1.div(50, 30);
        System.out.println(splus);
        System.out.println(sminus);
        System.out.println(smultiple);
        System.out.println(sdiv);
    }
}
