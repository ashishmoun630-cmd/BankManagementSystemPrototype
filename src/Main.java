import Services.BankingService;

import java.util.Scanner ;

public class Main{
    public static void main(String[] args){
        BankingService bankingService = new BankingService() ;
        bankingService.start() ;
        
    }
}