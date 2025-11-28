package School_Class;

public class cryTest01 {
    public static void main(String[] args) {
        School_Class.Animal dog = new School_Class.Dog();
        School_Class.Animal cat = new School_Class.Cat();

        System.out.print("개: ");
        dog.cry();

        System.out.print("고양이: ");
        cat.cry();
    }
}