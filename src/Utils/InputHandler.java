package Utils;

import Models.Account;

import java.io.BufferedReader;
import java.io.FileNotFoundException ;
import java.io.FileReader;
import java.io.IOException;

public class InputHandler {
    private BufferedReader bufferedReader ;
    private String ReceivedInput ;
    private long[] ReceivedInputLongFormated ;
    public InputHandler(String filePath ) {
        try {
            this.bufferedReader = new BufferedReader(new FileReader(filePath) ) ;
            this.ReceivedInputLongFormated = new long[1] ;
        }
        catch (FileNotFoundException e ) {e.printStackTrace(); }

    }

    public void takeInput() {
        try {
            while ((this.ReceivedInput = this.bufferedReader.readLine()) == null) {
                try { Thread.sleep(250); }
                catch (Exception e) { e.printStackTrace(); }
            }
        }
        catch (IOException e ) {
            e.printStackTrace() ;
        }
    }

    public String nextString() {
        this.takeInput() ;
        return this.ReceivedInput.trim() ;
    }

    public long nextLong() {
        this.takeInput();
        OtherUsefulUtilities.isParseable(this.ReceivedInput, this.ReceivedInputLongFormated);
        return this.ReceivedInputLongFormated[0];
    }

    public Double nextDouble(){
        return (double) nextLong() ;
    }




}
