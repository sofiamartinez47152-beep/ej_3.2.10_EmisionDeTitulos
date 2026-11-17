public class TituloNacional implements TituloPropiedad{
    private String cuitTitular;
    private String codigoInmuebleUnico;

    public TituloNacional(String cuitTitular, String codigoInmuebleUnico){
        this.cuitTitular = cuitTitular;
        this.codigoInmuebleUnico = codigoInmuebleUnico;
    }
    @Override
    public String generarSelloNotarial(){
        return "Título Nacional (Federal) | CUIT Titular: " +cuitTitular+ " | CIU: " +codigoInmuebleUnico+ " | Firma Digital Avanzada AFIP/Registro";
    }
}