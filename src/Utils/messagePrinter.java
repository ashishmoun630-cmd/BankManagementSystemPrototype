package Utils;

import java.io.BufferedWriter ;
import java.io.FileWriter;
import java.io.IOException;

public class MessagePrinter {
    private BufferedWriter bufferedWriter ;


    public MessagePrinter(String filePath ){
        try {
            this.bufferedWriter = new BufferedWriter( new FileWriter(filePath) ) ;
        }
        catch ( IOException e) {e.printStackTrace(); }
    }

    public void writeMessage(String message ){
        try {
            this.bufferedWriter.write(message + '\n' ) ;
            this.bufferedWriter.flush() ;
            System.out.println(message) ;

        }catch (IOException e){ e.printStackTrace(); }
    }
}
