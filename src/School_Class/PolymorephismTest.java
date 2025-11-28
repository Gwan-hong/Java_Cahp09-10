package School_Class;

public class PolymorephismTest {
    public static void main(String[] args) {
        AnimalHandler handler = new AnimalHandler();

        Animal02 dog = new Dog02();
        Animal02 cat = new Cat02();
        Animal02 duck = new Duck02();

        handler.doAction(dog);
        handler.doAction(cat);
        handler.doAction(duck);


    }
}
