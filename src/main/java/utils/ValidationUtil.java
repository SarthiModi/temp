package utils;

public class ValidationUtil {

    public static boolean isEmpty(String s){
        return s == null || s.trim().isEmpty();
    }

    public static boolean isValidNumber(String s){
        try{
            Double.parseDouble(s);
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public static boolean isValidEmail(String email){
        return email.contains("@") && email.contains(".");
    }
}