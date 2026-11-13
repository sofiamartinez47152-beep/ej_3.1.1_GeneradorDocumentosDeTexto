public class GestorTextoPlano extends GestorDocumentos{
    @Override
    public Documento crearDocumento(){
        return new DocumentoTextoPlano(); //Fábrica especializada en crear texto plano
    }
}
