package Books;

public class Student extends User{

    public Student(int user_id,String password){
        super(user_id,password);
    }

    @Override
    public String getrole() {
        return "Student";
    }
}
