package Utils;

public class pinHasherAndAuthenticator {
    public static String pinHash(String pin ) {
        return pin ;
    }
    public static boolean authenticate(String pin , String pinHash ) {
        return pinHash.equals( pinHash(pin) ) ;
    }
}
