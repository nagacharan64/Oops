//Encapsulation
// it hides the data
// it provides the data
class Bike {
    private String brand;
    private int speed;

    // Setter for brand
    void setBrand(String b) {
        brand = b;
    }

    // Getter for brand
    String getBrand() {
        return brand;
    }

    // Setter for speed
    void setSpeed(int s) {
        speed = s;
    }
    void setspeed(int s){
        if(s < 0){
            speed = s;
        }else{
            System.out.print("Invalid speed");
        }
    }
    int getspeed(){
        return speed;
    }

    // Getter for speed
    int getSpeed() {
        return speed;
    }

    // Method to display details
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);

    }
    public static void main(String[] args) {

        Bike b1 = new Bike();   // object creation

        b1.setBrand("Yamaha");
        b1.setSpeed(100);
        b1.setspeed(-100);

        System.out.println(b1.getBrand());
        System.out.println(b1.getSpeed());
        System.out.println(b1.getspeed());

        b1.display();
    }
}

// Main class to run program



