public class CreadorProvincial extends CreadorTitulo{
    @Override
    public TituloPropiedad crearTitulo(String dniTitular, String numeroMatricula){
        return new TituloProvincial(dniTitular, numeroMatricula); //Fábrica especializada en registro provincial
    }
}