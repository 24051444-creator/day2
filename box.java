import java.util.Scanner;

class box {
    int length;
    int width;
    int height;

    public box(int length, int width, int height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    int volume() {
        return length * width * height;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length, width, height:");

        int length = sc.nextInt();
        int width = sc.nextInt();
        int height = sc.nextInt();

        box obj = new box(length, width, height);

        System.out.println("The volume is " + obj.volume());
    }
}

