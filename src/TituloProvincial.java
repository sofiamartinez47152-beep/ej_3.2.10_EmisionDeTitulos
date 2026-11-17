public class TituloProvincial implements TituloPropiedad{
    private String dniTitular;
    private String numeroMatricula;

    public TituloProvincial(String dniTitular, String numeroMatricula){
        this.dniTitular = dniTitular;
        this.numeroMatricula = numeroMatricula;
    }
    @Override
    public String generarSelloNotarial(){
        return "Título Provincial | Titular DNI: " +dniTitular+ " | Matrícula: " +numeroMatricula+ " | Sello Registral Local Válido";
    }
}