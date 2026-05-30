// Clase TarjetaCredito.
//
// Esta clase representa una forma de pago
// mediante tarjeta de crédito.
//
// Hereda de FormaPago.
//
// Gracias a la herencia, TarjetaCredito
// reutiliza:
//
// - idPago
// - importe
// - procesarPago()
// - toString()
//
// aunque posteriormente puede modificar
// algunos de esos comportamientos.
public class TarjetaCredito extends FormaPago {

    // Número de tarjeta.
    //
    // private significa que únicamente
    // esta clase puede acceder directamente
    // a este atributo.
    //
    // Ejemplo:
    // 1234-5678-9012-3456
    private String numTarjeta;

    // Nombre del titular de la tarjeta.
    //
    // Ejemplo:
    // "Juan Pérez"
    private String titular;

    // Constructor de TarjetaCredito.
    //
    // Recibe:
    // - idPago
    // - importe
    // - numTarjeta
    // - titular
    //
    // Cuando creamos un objeto:
    //
    // TarjetaCredito t =
    //      new TarjetaCredito(
    //          1,
    //          150,
    //          "1234",
    //          "Juan");
    //
    // este constructor se ejecutará automáticamente.
    public TarjetaCredito(int idPago,
                          double importe,
                          String numTarjeta,
                          String titular) {

        // Llamada al constructor de la clase padre.
        //
        // super(...) sirve para ejecutar
        // el constructor de FormaPago.
        //
        // Gracias a esto, la clase padre
        // inicializa:
        //
        // idPago
        // importe
        super(idPago, importe);

        // Inicializamos el número de tarjeta.
        this.numTarjeta = numTarjeta;

        // Inicializamos el titular.
        this.titular = titular;
    }

    // Método procesarPago().
    //
    // Este método existe también en FormaPago.
    //
    // Al volver a declararlo aquí,
    // estamos realizando una sobrescritura
    // (override).
    //
    // Esto permite que una tarjeta procese
    // el pago de forma distinta a otros
    // métodos de pago.
    public void procesarPago() {

        // this.importe es un atributo heredado
        // de FormaPago.
        //
        // Aunque importe no existe físicamente
        // en esta clase, podemos utilizarlo
        // porque lo heredamos.
        System.out.println(
                "Procesando pago por tarjeta "
                        + this.importe
                        + "€"
        );
    }

    // Método toString().
    //
    // Sobrescribimos el método heredado
    // para mostrar información más completa
    // específica de una tarjeta.
    //
    // Este método se ejecutará automáticamente
    // cuando hagamos:
    //
    // System.out.println(objeto);
    //
    // Java llamará internamente a:
    //
    // objeto.toString()
    @Override
    public String toString() {

        // Creamos un StringBuilder.
        //
        // Es una forma eficiente de construir
        // cadenas de texto largas.
        StringBuilder sb =
                new StringBuilder("TarjetaCredito{");

        // Añadimos el número de tarjeta.
        sb.append("numTarjeta='")
                .append(numTarjeta)
                .append('\'');

        // Añadimos el titular.
        sb.append(", titular='")
                .append(titular)
                .append('\'');

        // Añadimos el idPago heredado.
        //
        // Observa que no existe dentro
        // de esta clase.
        //
        // Lo heredamos de FormaPago.
        sb.append(", idPago=")
                .append(idPago);

        // Añadimos el importe heredado.
        sb.append(", importe=")
                .append(importe);

        // Cerramos la representación textual.
        sb.append('}');

        // Convertimos StringBuilder a String
        // y devolvemos el resultado.
        return sb.toString();
    }
}