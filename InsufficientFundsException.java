package ExceptionHandling16July.AtmCash;

public class InsufficientFundsException extends  Exception{
    InsufficientFundsException(String msg) {
        super(msg);
    }
}
