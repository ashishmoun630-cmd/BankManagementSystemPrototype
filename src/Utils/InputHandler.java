package Utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException ;
import java.io.FileReader;
import java.io.IOException;

public class InputHandler {
    private BufferedReader bufferedReader ;
    private String ReceivedInput ;
    public InputHandler(String filePath ) {
        try {
            this.bufferedReader = new BufferedReader(new FileReader(filePath) ) ;
        }
        catch (FileNotFoundException e ) {e.printStackTrace(); }

    }

    public String nextString(){
        try {
            while ( (this.ReceivedInput = this.bufferedReader.readLine()) == null ) {
                try { Thread.sleep(250); }
                catch (Exception e) {e.printStackTrace();}
            }
            return this.ReceivedInput.trim() ;
        }
        catch (IOException e ) {e.printStackTrace(); }
        return null ;
    }


}
