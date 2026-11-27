package ua.edu.cdu.lab2;

/**
 * Виняток: сума зняття перевищує баланс рахунку.
 */
public class InsufficientFundsException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InsufficientFundsException(double requested, double balance) {
        super("Недостатньо коштів: запитано " + requested + ", на рахунку " + balance);
    }
}
