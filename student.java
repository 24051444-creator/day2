import java.util.Scanner;

class Student {
    int roll;
    String name;
    float cgpa;
}

 class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        // Input details
        for (int i = 0; i < n; i++) {
            s[i] = new Student();

            System.out.println("Enter Roll No, Name and CGPA of student " + (i + 1));
            s[i].roll = sc.nextInt();
            s[i].name = sc.next();
            s[i].cgpa = sc.nextFloat();
        }
        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            System.out.println(
                    "Roll No: " + s[i].roll +
                            ", Name: " + s[i].name +
                            ", CGPA: " + s[i].cgpa
            );
        }


        float minCgpa = s[0].cgpa;
        String minName = s[0].name;

        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < minCgpa) {
                minCgpa = s[i].cgpa;
                minName = s[i].name;
            }
        }

        System.out.println("\nStudent with lowest CGPA: " + minName);
    }
}
