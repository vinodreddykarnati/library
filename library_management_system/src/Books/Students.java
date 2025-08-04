package Books;

public class Students {
    private int student_id;
    private String student_name;

    public Students(int student_id, String student_name) {
        this.student_id = student_id;
        this.student_name = student_name;
    }

    public int getId() {
        return student_id;
    }

    public String getName() {
        return student_name;
    }

    @Override
    public String toString() {
        return "Student ID: " + student_id + ", Name: " + student_name;
    }
}
