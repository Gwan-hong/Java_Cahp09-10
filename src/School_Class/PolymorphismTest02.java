package School_Class;

public class PolymorphismTest02 {
    public static void main(String[] args) {
        Byer me = new Byer(20000);
        me.buy(new Wodong(),3);
        me.buy(new Noodle(),2);
        me.buy(new Mixnoodle(),2);
    }
}
