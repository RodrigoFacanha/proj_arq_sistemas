package observer;

public class EmailNotification implements PaymentObserver {
    @Override
    public void update(String status) {
        System.out.println("Enviando email: Status do pagamento - " + status);
    }
}
