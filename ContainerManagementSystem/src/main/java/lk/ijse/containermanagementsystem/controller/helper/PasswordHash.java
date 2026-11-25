package lk.ijse.containermanagementsystem.controller.helper;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordHash {
    
    public static String passwordHasher(String password){
        String bcryptHashString = BCrypt.withDefaults().hashToString(12, password.toCharArray());
        return bcryptHashString;
    }
    
    public static boolean passwordVerifyer(String password, String bcryptHashString){
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), bcryptHashString);
        return result.verified;    
    }    
}
