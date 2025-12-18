class Subtract {

    void subtract(int a, int b) {
        System.out.println("Subtraction of two integers: " + (a - b));
    }

    // subtract three integers
    void subtract(int a, int b, int c) {
        System.out.println("Subtraction of three integers: " + (a - b - c));
    }
    void subtract(double a, double b) {
        System.out.println("Subtraction of two doubles: " + (a - b));
    }
}
class SubtractDemo {
    public static void main(String[] args) {

        Subtract obj = new Subtract();

        // calling different overloaded methods
        obj.subtract(10, 5);
        obj.subtract(20, 5, 3);
        obj.subtract(15.5, 4.2);
    }
}
