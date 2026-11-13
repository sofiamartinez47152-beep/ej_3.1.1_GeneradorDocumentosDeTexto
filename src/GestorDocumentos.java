public abstract class GestorDocumentos {
    //Metodo fábrica
    public abstract Documento crearDocumento();
    public void procesarApertura(){
        Documento doc = crearDocumento(); //Pide el objeto a la fábrica correspondiente
        System.out.println("Realizando verificaciones de seguridad...");
        doc.abrir(); //Usa el producto de forma genérica.
    }
}
