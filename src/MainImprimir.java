public class MainImprimir  {
    public static void main(String[] args) {
        Imprimible libro = new Libro("Cabaña", "Jorge");
        Imprimible cuenta = new CuentaBancaria("Albaro", 200);

        libro.imprimir();
        System.out.println("---------------------");
        cuenta.imprimir();
    }
}
