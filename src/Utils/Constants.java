package Utils;

public class Constants {
    public final static String AccDAO_Output_FilePath =
            "res/AccountDAO_OutPutFile.txt" ;
    public final static String AccDAO_Input_FilePath =
            "res/AccountDAO_InPutFile.txt" ;

    public record AccountTable() {
        public record ColumnIndex() {
            public static int
                    Account_Number = 1 ,
                    Holder_s_Name = 2 ,
                    Gender = 3 ,
                    Pin_Hash = 4 ,
                    balance = 5 ;
        }
    }

    public record TransactionsTable() {
        record ColumnIndex() {
            //
        }
    }

}
