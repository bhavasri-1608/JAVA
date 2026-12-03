class Student_Record {
    int rollNo;
    String name;
    double mark;
    Student_Record() {
        this(0, "Unknown", 0.0);
    }
    Student_Record(int rollNo, String name, double mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }
    Student_Record(Student_Record s) {
        this(s.rollNo, s.name, s.mark);
    }
    void display() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
    }
    public static void main(String[] args) {
        Student_Record s1 = new Student_Record(101, "Bhavi", 95.5);
        Student_Record s2 = new Student_Record(s1);
        System.out.println("Original Student:");
        s1.display();
        System.out.println("\nCopied Student:");
        s2.display();
    }
}
