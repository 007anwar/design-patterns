package structural.ncor;

public class Test {
    public static void main(String[] args) {
        FraudCheck fraudCheck = new FraudCheck();
        BalanceCheck balanceCheck = new BalanceCheck();
        ProcessPayment processPayment = new ProcessPayment();
        balanceCheck.setNext(processPayment);
        fraudCheck.setNext(balanceCheck);
        fraudCheck.processPayment(new Payment(1L, 99.0, 1234L, 4321L));
    }
}
