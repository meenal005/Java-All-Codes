package btech;

public class Student {
    private int rollNo;
    private String name;
    private double[] marks;

    // Parameterized Constructor
    public Student(int rollNo, String name, double[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Getter method for marks
    public double[] getMarks() {
        return marks;
    }

    // Display Method
    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.print("Marks: ");
        for(double m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
    }
}
