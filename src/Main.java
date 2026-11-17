public class Main {
    public static void main(String[] args) {
        System.out.println("\nPrueba 1: Emisión exitosa de Título Provincial: ");
        CreadorTitulo emisorProvincial = new CreadorProvincial();
        emisorProvincial.procesarEmision("35123456", "MAT-98765-A");

        System.out.println("\nPrueba 2: Error por falta de datos obligatorios (Matrícula vacía): ");
        emisorProvincial.procesarEmision("35123456", ""); //Debe rechazar la creación

        System.out.println("\nPrueba 3: Emisión exitosa de Título Nacional: ");
        CreadorTitulo emisorNacional = new CreadorNacional();
        emisorNacional.procesarEmision("20-33445566-9", "CIU-ARG-2026-001");
    }
}