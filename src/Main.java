public class Main {
    public static void main(String[] args){
        GestorDocumentos gestor1 = new GestorTextoPlano(); //Usa la fábrica de texto plano
        gestor1.procesarApertura();
        System.out.println();
        GestorDocumentos gestor2 = new GestorEnriquecido(); //Usa la fábrica de documentos enriquecidos
        gestor2.procesarApertura();
    }
}
