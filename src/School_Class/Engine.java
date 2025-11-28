package School_Class;

class Engine {
    String capacity;
    String fuel;
    private int price = 20000000;
    public Engine(int cc, int fuel) {
        if (cc == 1) {
            capacity = "2000cc이하";
            price += 0;
        } else {
            capacity = "2000cc이상";
            price += 10000000;
        }
        if (fuel == 1) {
            this.fuel = "가솔린";
            price += 5000000;
        } else {
            this.fuel = "디젤";
        }
    }
    public int getPrice(){
        return price;
    }
}

