public class CreadorNacional extends CreadorTitulo {
    @Override
    public TituloPropiedad crearTitulo(String cuitTitular, String codigoInmuebleUnico){
        return new TituloNacional(cuitTitular, codigoInmuebleUnico); //Fábrica especializada en registro nacional
    }
}