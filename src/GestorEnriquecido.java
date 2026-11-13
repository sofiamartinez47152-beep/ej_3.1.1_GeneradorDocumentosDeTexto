public class GestorEnriquecido extends GestorDocumentos{
    @Override
    public Documento crearDocumento(){
        return new DocumentoEnriquecido(); //Fábrica especializada en crear documentos enriquecidos
    }
}
