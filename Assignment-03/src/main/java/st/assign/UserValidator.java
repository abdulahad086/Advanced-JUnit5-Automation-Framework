package st.assign;

public class UserValidator {
    public boolean isValidUsername(String username) {
        if (username == null || username.length() < 5) return false;
        if (username.length() > 20) return false;
        return username.matches("^[a-zA-Z0-9]+$");
    }
    
    public boolean isValidAge(int age) {
        return age >= 18 && age <= 120;
    }
}