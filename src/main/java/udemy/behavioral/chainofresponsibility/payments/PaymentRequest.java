package udemy.behavioral.chainofresponsibility.payments;

public class PaymentRequest {
    private double balance;
    private boolean isAuthenticated;
    private boolean isFraudDetected;

    public PaymentRequest(double balance, boolean isAuthenticated, boolean isFraudDetected) {
        this.balance = balance;
        this.isAuthenticated = isAuthenticated;
        this.isFraudDetected = isFraudDetected;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean getIsAuthenticated() {
        return isAuthenticated;
    }

    public void setIsAuthenticated(boolean isAuthenticated) {
        this.isAuthenticated = isAuthenticated;
    }

    public boolean isFraudDetected() {
        return isFraudDetected;
    }

    public void setFraudDetected(boolean fraudDetected) {
        isFraudDetected = fraudDetected;
    }
}
