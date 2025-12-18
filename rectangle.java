

import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class rectangle {
    int  length;
    int  breadth;
    int area;
    int perimeter;

    public rectangle(int i, int i1) {
    }


    void rectangle(int length, int breadth) {

        this.length = length;
        this.breadth = breadth;
    }
    void read() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length and breadth");
        length = sc.nextInt();
        breadth = sc.nextInt();
    }
    void calculate() {
        area = length * breadth;
        perimeter = 2 * (length +breadth);
    }
    public void display() {
        System.out.println("area" + area);
        System.out.println("perimeter" + perimeter);
    }

    public static void main(String[] args) {
        rectangle r1=new rectangle(4,5);
        r1.read();
        r1.calculate();
        r1.display();
    }
}