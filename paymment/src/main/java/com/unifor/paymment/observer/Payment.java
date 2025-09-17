package observer;

import java.util.ArrayList;
import java.util.List;

public class Payment implements PaymentSubject {
    private List<PaymentObserver> observers = new ArrayList<>();
    private String status;

    @Override
    public void registerObserver(PaymentObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(PaymentObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (PaymentObserver observer : observers) {
            observer.update(status);
        }
    }

    public void processPayment() {
        System.out.println("Processando pagamento...");
        this.status = "Pagamento Processado";
        notifyObservers();
    }

    public void failPayment() {
        System.out.println("Falha no pagamento...");
        this.status = "Pagamento Falhou";
        notifyObservers();
    }
}
