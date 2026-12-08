package Utils;

public class PinHasherAndAuthenticator {
    public static String pinHash(String pin ) {
        return pin ;
    }
    public static boolean authenticate(String pin , String pinHash ) {
        return pinHash.equals( pinHash(pin) ) ;
    }
}
