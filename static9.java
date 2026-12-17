class User {
    String username;
    int loginAttempts;
    boolean isLocked;
    static int maxAttempts = 3;
    static {
        System.out.println("Login Security Policy Loaded");
    }
    User(String username) {
        this.username = username;
        loginAttempts = 0;
        isLocked = false;
    }
    void login(boolean correctPassword) {
        if (isLocked) {
            System.out.println(username + " account is locked");
        } else if (correctPassword) {
            System.out.println(username + " logged in successfully");
            loginAttempts = 0;
        } else {
            loginAttempts++;
            System.out.println(username + " entered incorrect password");
            if (loginAttempts >= maxAttempts) {
                isLocked = true;
                System.out.println(username + " account is locked");
            }
        }
    }
    static boolean canLogin(User user) {
        return !user.isLocked;
    }
}
public class static9 {
    public static void main(String[] args) {
        User u1 = new User("Bhavi");
        User u2 = new User("Anu");
        User u3 = new User("Priya");
        u1.login(true);
        u2.login(false);
        u2.login(false);
        u2.login(false);
        u3.login(false);
        System.out.println("Can Bhavi login? " + User.canLogin(u1));
        System.out.println("Can Anu login? " + User.canLogin(u2));
        System.out.println("Can Priya login? " + User.canLogin(u3));
    }
}
