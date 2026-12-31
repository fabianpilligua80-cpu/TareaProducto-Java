public class TareaProducto {
    public static void main(String[] args) {
        Producto p1 = new Producto("Teclado mecanico", 45.50, 12);
        Producto p2 = new Producto("Mouse inalambrico", 18.00, 30);

        System.out.println(" LISTA DE PRODUCTOS ");
        p1.mostrarInformacion();
        p2.mostrarInformacion();

        System.out.println(" PRUEBA DE VALIDACION ");
        System.out.println("Intentando cambiar el precio del teclado a -15.00...");
        p1.setPrecio(-15.00);

        System.out.println("\nDatos del producto 1 despues del intento:");
        p1.mostrarInformacion();
    }
}
