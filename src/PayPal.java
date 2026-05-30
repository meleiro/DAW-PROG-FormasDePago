public class PayPal extends FormaPago {

    private String email;

    public PayPal(int idPago, double importe, String email) {
        super(idPago, importe);
        this.email = email;
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago por PayPal " + this.importe + "€");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("PayPal{");
        sb.append("email='").append(email).append('\'');
        sb.append(", idPago=").append(idPago);
        sb.append(", importe=").append(importe);
        sb.append('}');
        return sb.toString();
    }
}
