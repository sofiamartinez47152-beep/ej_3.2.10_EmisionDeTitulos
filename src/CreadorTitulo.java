public abstract class CreadorTitulo {
    //Metodo fábrica: Las subclases implementan la creación del título específico
    public abstract TituloPropiedad crearTitulo(String identificador, String datosRegistrales) throws Exception;
    //Valida integridad y datos obligatorios de la jurisdicción antes de permitir la emisión
    public void procesarEmision(String identificador, String datosRegistrales){
        try{
            System.out.println("Validando identidad, antecedentes y datos registrales obligatorios...");
            //Impide la creación si faltan datos obligatorios de la jurisdicción
            if(identificador == null || identificador.trim().isEmpty()){
                throw new IllegalArgumentException("El identificador del titular (DNI/CUIT) es obligatorio.");
            }
            if(datosRegistrales == null || datosRegistrales.trim().isEmpty()){
                throw new IllegalArgumentException("Los datos registrales de la propiedad (Matrícula/CIU) son obligatorios.");
            }
            //Si pasa las validaciones de seguridad, invoca el metodo fábrica
            TituloPropiedad titulo = crearTitulo(identificador, datosRegistrales);
            String sello = titulo.generarSelloNotarial();
            System.out.println("Título de propiedad emitido y registrado con éxito:\n" +sello);
        }catch(Exception e){
            System.out.println("Emisión notarial rechazada: " +e.getMessage());
        }
    }
}