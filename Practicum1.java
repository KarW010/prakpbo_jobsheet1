public class Practicum1 {
    // Attributes for 10 AirConditioners
    static String brand1 = "LG";       static int temp1 = 24;   static String mode1 = "Cool";
    static String brand2 = "Samsung";  static int temp2 = 22;   static String mode2 = "Heat";
    static String brand3 = "Panasonic";static int temp3 = 25;   static String mode3 = "Cool";
    static String brand4 = "Daikin";   static int temp4 = 26;   static String mode4 = "Fan";
    static String brand5 = "Mitsubishi";static int temp5 = 23;  static String mode5 = "Cool";
    static String brand6 = "Sharp";    static int temp6 = 24;   static String mode6 = "Dry";
    static String brand7 = "Toshiba";  static int temp7 = 27;   static String mode7 = "Cool";
    static String brand8 = "Gree";     static int temp8 = 22;   static String mode8 = "Heat";
    static String brand9 = "Hitachi";  static int temp9 = 25;   static String mode9 = "Fan";
    static String brand10 = "Polytron";static int temp10 = 24;  static String mode10 = "Cool";

    // Behavior functions
    public static void increaseTemperature(String brand, int temp) {
        temp += 1;
        System.out.println(brand + " temperature increased to " + temp + "°C");
    }

    public static void changeMode(String brand, String newMode) {
        System.out.println(brand + " changed mode to " + newMode);
    }

    public static void main(String[] args) {
        // Try functions with some objects
        increaseTemperature(brand1, temp1);
        changeMode(brand1, "Fan");

        increaseTemperature(brand5, temp5);
        changeMode(brand5, "Dry");

        increaseTemperature(brand8, temp8);
        changeMode(brand8, "Cool");
    }
}