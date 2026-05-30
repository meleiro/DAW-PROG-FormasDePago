public class Bizum extends FormaPago {

    private String telefono;

    public Bizum(int idPago, double importe, String telefono) {
        super(idPago, importe);
        this.telefono = telefono;
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago por Bizum " + this.importe + "€");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bizum{");
        sb.append("telefono='").append(telefono).append('\'');
        sb.append(", idPago=").append(idPago);
        sb.append(", importe=").append(importe);
        sb.append('}');
        return sb.toString();
    }
}