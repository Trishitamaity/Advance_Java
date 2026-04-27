package com;

public class Validator {
    public static boolean emailValidate(String email){
        return email.endsWith("@gmail.com");
    }
    public static boolean mobileValidate(long phone_number){
    	String m = String.valueOf(phone_number);
        return m.matches("[6-9][0-9]{9}");
    }
    public static boolean passwordValidate(String password){
        return password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=]).{4,}");
    }
}