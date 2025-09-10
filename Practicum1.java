public class Practicum1 {
    // Variables for 10 cars
    static String brand1 = "Toyota";   static int speed1 = 0;   static int fuel1 = 50;
    static String brand2 = "Honda";    static int speed2 = 0;   static int fuel2 = 40;
    static String brand3 = "BMW";      static int speed3 = 0;   static int fuel3 = 60;
    static String brand4 = "Suzuki";   static int speed4 = 0;   static int fuel4 = 30;
    static String brand5 = "Ford";     static int speed5 = 0;   static int fuel5 = 70;
    static String brand6 = "Mazda";    static int speed6 = 0;   static int fuel6 = 45;
    static String brand7 = "Nissan";   static int speed7 = 0;   static int fuel7 = 55;
    static String brand8 = "Tesla";    static int speed8 = 0;   static int fuel8 = 80;
    static String brand9 = "Kia";      static int speed9 = 0;   static int fuel9 = 35;
    static String brand10 = "Hyundai"; static int speed10 = 0;  static int fuel10 = 65;

    // Behavior functions
    public static void increaseSpeed(String brand, int speed) {
        speed += 10;
        System.out.println(brand + " is now running at " + speed + " km/h");
    }

    public static void refuel(String brand, int fuel) {
        fuel += 20;
        System.out.println(brand + " refueled. Fuel is now " + fuel + " liters");
    }

    public static void main(String[] args) {
        // Try functions
        increaseSpeed(brand1, speed1);
        refuel(brand1, fuel1);

        increaseSpeed(brand5, speed5);
        refuel(brand5, fuel5);

        increaseSpeed(brand8, speed8);
        refuel(brand8, fuel8);
    }
}