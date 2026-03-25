// we can reuse the code
//instead of rewriting the code
public class Vehicle {
    private int speed;
    void setSpeed(int s){
        speed = s;
    }
    int getSpeed(){
        return speed;
    }
    void fuel(){
        System.out.println("Vehicle runs on fuel");
    }
    class Bike extends Vehicle {
        void display(){
            System.out.println("speed: " + getSpeed());
        }
    }
    public static void main(String[] args){
        Bike b1 = new Bike();
        b1.setSpeed(120);
        b1.fuel();
        b1.getSpeed();
        b1.display();
    }
}
