package School_Class;

class RiceRamyon extends Ramyon {
    String topp = "떡";

    void topping() {
        System.out.println(topp + "을 넣는다");

    }

}

class CheeseRamyon extends Ramyon {
    String topp = "치즈";

    void topping() {
        System.out.println(topp + "치즈를 넣는다");

    }
}
