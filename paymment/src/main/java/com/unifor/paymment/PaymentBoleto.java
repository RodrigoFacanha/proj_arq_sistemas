public class BoletoPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Pagamento via boleto no valor de R$" + amount + " processado.");
    }
}
