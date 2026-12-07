package Utils;

public class OtherUsefulUtilities {
    static boolean isParseable(String s , long[] arrayToReturnTheFormatedValue ){
        try {
            arrayToReturnTheFormatedValue[0] = Long.parseLong(s) ;
            return true ;
        } catch (NumberFormatException e) {
            arrayToReturnTheFormatedValue[0] = -1 ;
            return false ;
        }
    }


}
