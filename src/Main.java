// Clase principal.
//
// El programa comienza ejecutándose aquí.
public class Main {

    public static void main(String[] args) {

        // =====================================
        // CREACIÓN DE OBJETOS
        // =====================================

        TarjetaCredito tarjeta =
                new TarjetaCredito(
                        1,
                        150.50,
                        "1234-5678-9012",
                        "Ana López"
                );

        PayPal paypal =
                new PayPal(
                        2,
                        89.99,
                        "ana@gmail.com"
                );

        Bizum bizum =
                new Bizum(
                        3,
                        25.00,
                        "600123456"
                );

        // =====================================
        // MOSTRAR OBJETOS
        // =====================================

        System.out.println("=== OBJETOS ===");

        System.out.println(tarjeta);

        System.out.println(paypal);

        System.out.println(bizum);

        // =====================================
        // PROCESAR PAGOS
        // =====================================

        System.out.println();
        System.out.println("=== PROCESAR PAGOS ===");

        tarjeta.procesarPago();

        paypal.procesarPago();

        bizum.procesarPago();

    }
}