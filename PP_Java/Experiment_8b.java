// Renamed class to follow CamelCase capitalization standards
class Experiment_8b {
    String brand;
    int year;

    // Parameterized Constructor matching the new class name
    Experiment_8b(String b, int y) {
        brand = b;
        year = y;
        System.out.println("Constructor called: Experiment_8b object created.");
    }

    void display() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public static void main(String[] args) {
        // Changed the confusing variable name 'Experiment_8b' to a clean name 'car'
        Experiment_8b car = new Experiment_8b("Toyota", 2024);
        car.display();
    }
}
