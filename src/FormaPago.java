// Importamos la clase Scanner.
//
// Scanner pertenece al paquete java.util.
//
// Sirve para leer datos introducidos por el usuario,
// por ejemplo desde teclado.
import java.util.Scanner;

// Declaramos la clase FormaPago.
//
// Esta clase representa una forma genérica de pago.
//
// Más adelante podría servir como clase padre
// para otras formas de pago más específicas:
//
// - TarjetaCredito
// - PayPal
// - Bizum
// - TransferenciaBancaria
public class FormaPago {

    // Atributo protegido idPago.
    //
    // protected significa que este atributo puede usarse:
    //
    // - dentro de esta misma clase
    // - dentro de clases hijas
    // - dentro del mismo paquete
    //
    // idPago representa el identificador del pago.
    //
    // Ejemplo:
    // 1, 2, 3, 1001...
    protected int idPago;

    // Atributo protegido importe.
    //
    // Representa la cantidad de dinero del pago.
    //
    // Al ser protected, las clases hijas también
    // podrán acceder directamente a este atributo.
    //
    // Ejemplo:
    // 49.99
    // 120.50
    // 300.00
    protected double importe;

    // Constructor de la clase FormaPago.
    //
    // Un constructor se ejecuta automáticamente
    // cuando se crea un objeto con new.
    //
    // Ejemplo:
    //
    // FormaPago pago = new FormaPago(1, 99.99);
    //
    // Parámetros:
    // - idPago: identificador del pago
    // - importe: cantidad del pago
    public FormaPago(int idPago, double importe) {

        // this.idPago hace referencia al atributo
        // del objeto actual.
        //
        // idPago sin this hace referencia al parámetro
        // recibido por el constructor.
        //
        // Esta línea copia el valor recibido
        // dentro del atributo del objeto.
        this.idPago = idPago;

        // Guardamos el importe recibido
        // en el atributo importe del objeto.
        this.importe = importe;
    }

    // Método procesarPago().
    //
    // Este método representa la acción de procesar un pago.
    //
    // Como esta clase es genérica, el mensaje también
    // es genérico.
    //
    // En clases hijas, este método podría sobrescribirse
    // usando @Override para dar comportamientos específicos.
    public void procesarPago() {

        // Mostramos por pantalla un mensaje indicando
        // que se está procesando el pago.
        //
        // this.importe accede al importe del objeto actual.
        System.out.println(
                "Procesando pago genérico de "
                        + this.importe
                        + "€"
        );

        // Math.round() redondea un número decimal
        // al entero más cercano.
        //
        // En este caso:
        //
        // 45.6 se redondea a 46.
        //
        // IMPORTANTE:
        // Aquí el resultado no se guarda en ninguna variable,
        // por lo que esta línea se ejecuta pero no se aprovecha.
        Math.round(45.6);

        // Creamos un objeto Scanner para leer datos
        // introducidos por teclado.
        //
        // System.in representa la entrada estándar,
        // normalmente el teclado.
        Scanner sc = new Scanner(System.in);

        // Leemos un número entero introducido por el usuario.
        //
        // El programa se quedará esperando hasta que
        // el usuario escriba un número y pulse Enter.
        int n1 = sc.nextInt();

        // IMPORTANTE:
        //
        // En este código, n1 se lee pero no se utiliza después.
        //
        // Por tanto, esta línea sirve como ejemplo de lectura,
        // pero no afecta al pago.
    }

    // Sobrescribimos el método toString().
    //
    // toString() pertenece originalmente a la clase Object.
    //
    // Todas las clases de Java heredan de Object,
    // aunque no lo escribamos explícitamente.
    //
    // Este método sirve para indicar cómo queremos
    // representar un objeto como texto.
    //
    // Por ejemplo, si hacemos:
    //
    // System.out.println(pago);
    //
    // Java llamará automáticamente a:
    //
    // pago.toString()
    @Override
    public String toString() {

        // Creamos un StringBuilder.
        //
        // StringBuilder sirve para construir cadenas de texto
        // de forma más eficiente que concatenar muchos Strings.
        //
        // Comenzamos el texto con:
        //
        // FormaPago{
        StringBuilder sb = new StringBuilder("FormaPago{");

        // Añadimos el nombre del atributo idPago
        // y su valor.
        sb.append("idPago=").append(idPago);

        // Añadimos una coma y el valor del importe.
        sb.append(", importe=").append(importe);

        // Cerramos la llave final del texto.
        sb.append('}');

        // Convertimos el StringBuilder en String
        // y lo devolvemos.
        return sb.toString();
    }
}