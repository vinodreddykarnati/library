package Books;

public class admin extends User{

    public admin(int user_id, String password) {
        super(user_id, password);
    }

    @Override
    public String getrole(){
        return "admin";
    }

}
