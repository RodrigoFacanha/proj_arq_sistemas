package observer;

public interface PaymentSubject {
    void registerObserver(PaymentObserver observer);
    void removeObserver(PaymentObserver observer);
    void notifyObservers();
}
