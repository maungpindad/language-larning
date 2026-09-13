package oop;

class Car {
    String brand;
    String color;
    int speed;

    void gas() {
        speed += 10;
    }

    void brake() {
        speed -= 5;
    }

    void horn() {
        System.out.println("toot tot toot");
    }
}

public class Java_oop_basic {
    public static void main(String[] args) {
        Car steveCar = new Car();

        steveCar.brand = "Volkswagen";
        steveCar.color = "Black as fuck";
        steveCar.speed = 0;

        steveCar.gas();
        steveCar.horn();
    }
}