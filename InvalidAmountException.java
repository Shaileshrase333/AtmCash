package ExceptionHandling16July.AtmCash;

public class InvalidAmountException extends Exception {
    InvalidAmountException(String msg) {
        super(msg);
    }
}
