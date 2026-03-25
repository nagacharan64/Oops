// Oops is creating blueprints(classes) and create real objects from it
// 1. Class vs object
// class  = design ex: car
// object = real thing ex: mycar
public class Car { // bluelprint is created
    String color; // property of car
    int speed; // property of car
    void start(){  // behavior
        System.out.print("car is started");
    }
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.color = "red";
        c1.speed = 120;
        c1.start();
        // car = type
        // c1  = object name
        // new car = memory creation
    }
}
