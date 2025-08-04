package Books;

public abstract class User {
    private int user_id;
    private String password;


    public User(int user_id,String password){
        this.user_id = user_id;
        this.password = password;

    }

    public boolean login(int uid,String upassword){
        return (this.user_id == uid) && this.password.equals(upassword);
    }

    public int getId(){
        return user_id;
    }

    public String getRole() {
        return "user";
    }

    public abstract String getrole();
}

