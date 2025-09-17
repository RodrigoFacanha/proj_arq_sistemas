public class BoletoPaymentAdapter implements Payment {
    private ExternalBoletoService boletoService;

    public BoletoPaymentAdapter(ExternalBoletoService boletoService) {
        this.boletoService = boletoService;
    }

    @Override
    public void pay(double amount) {
        boletoService.realizarPagamentoViaBoleto(amount);
    }
}
