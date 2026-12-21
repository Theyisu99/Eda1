package misPruebas.examen2024Enero;

import java.util.TreeMap;
import java.util.TreeSet;

public class GestionArticulos {
    protected final TreeMap<String, TreeMap<String, TreeMap<String, Integer>>> datos = new TreeMap<>();

    public void add(String autorId, String articuloId, String... palabras) {
        TreeMap<String, TreeMap<String, Integer>> articulos = this.datos.get(autorId);
        if (articulos == null) {
            this.datos.put(autorId, articulos = new TreeMap<>());
        }
        TreeMap<String, Integer> palabrasFrecuencias = articulos.get(articuloId);
        if (palabrasFrecuencias == null) {
            articulos.put(articuloId, palabrasFrecuencias = new TreeMap<>());
        }
        for (String palabra : palabras) {
            Integer freq = palabrasFrecuencias.get(palabra);
            palabrasFrecuencias.put(palabra, freq == null ? 1 : freq + 1);
        }
    }

    // =========================================================================
    // TODO: Implementar reduce(String autorId)
    // =========================================================================
    // Devuelve un mapa (frecuencia -> conjunto de palabras) con el recuento
    // global de palabras sumado entre TODOS los artículos de autorId.
    //  - Si autorId es null o no existe en datos, devuelve un mapa vacío ({}).


            //autorId          articulo       palabra   frecuencia de palabra
    //TreeMap<String, TreeMap<String, TreeMap<String, Integer>>> datos = new TreeMap<>()
    public TreeMap<Integer, TreeSet<String>> reduce(String autorId) {
        //      palabra  / frecuencia
        TreeMap<String, Integer> resultAux = getPalabrasAutor(autorId);
        TreeMap<Integer, TreeSet<String>> result = new TreeMap<>();
        TreeSet<String> treeSetAux;

        for (var palabra :resultAux.entrySet()){
            Integer frq = palabra.getValue();
            treeSetAux = result.get(frq);
            if(treeSetAux==null){
                result.put(frq, treeSetAux=new TreeSet<>());

            }
            treeSetAux.add(palabra.getKey());




        }







        return result;
    }
    public TreeMap<String, Integer> getPalabrasAutor(String autorID) {
        TreeMap<String, Integer> result = new TreeMap<>();

        for(var mapaPrimerNivel : this.datos.entrySet()) { //
            if(mapaPrimerNivel.getKey()!=autorID) continue; // igual que el break pero no rompe el for

            for(var mapaSegundoNivel: mapaPrimerNivel.getValue().entrySet()) {

                for( var mapaTercerNivel: mapaSegundoNivel.getValue().entrySet()) {
                    String claveTercerNivel = mapaTercerNivel.getKey();
                    Integer frecuenciaOriginal = mapaTercerNivel.getValue();

                    Integer frq = result.get(claveTercerNivel)==null ? 0 :result.get(claveTercerNivel);
                    result.put(claveTercerNivel, frq +frecuenciaOriginal);







					/*if(!result.containsKey(claveTercerNivel)) {
						result.put(claveTercerNivel, frecuenciaOriginal);
					}else {
						int frecuenciaResult = result.get(claveTercerNivel);
						result.put(claveTercerNivel, frecuenciaOriginal+ frecuenciaResult);
						*/


                }
            }



        }

        return result;
    }

    public boolean check() {
        String esperadoDatos = "{autor01={articulo01={w01=1, w02=1, w03=1}, "
                + "articulo02={w01=1, w02=1, w03=1}, "
                + "articulo03={w01=2, w02=1, w04=1}}, "
                + "autor02={articulo04={w01=1, w02=1, w03=1}, "
                + "articulo05={w01=2, w02=1, w03=1}}, "
                + "autor03={articulo06={w03=3}}}";

        String esperadoAutor01 = "{1=[w04], 2=[w03], 3=[w02], 4=[w01]}";
        String esperadoAutor02 = "{2=[w02, w03], 3=[w01]}";
        String esperadoAutor03 = "{3=[w03]}";
        String esperadoInexistente = "{}";

        boolean d = this.toString().equals(esperadoDatos);
        boolean a1 = this.reduce("autor01").toString().equals(esperadoAutor01);
        boolean a2 = this.reduce("autor02").toString().equals(esperadoAutor02);
        boolean a3 = this.reduce("autor03").toString().equals(esperadoAutor03);
        boolean a99 = this.reduce("autor99").toString().equals(esperadoInexistente);

        System.out.println("[datos]    toString()        -> " + (d ? "OK" : "Error"));
        System.out.println("[autor01]  reduce(autor01)   -> " + (a1 ? "OK" : "Error"));
        System.out.println("[autor02]  reduce(autor02)   -> " + (a2 ? "OK" : "Error"));
        System.out.println("[autor03]  reduce(autor03)   -> " + (a3 ? "OK" : "Error"));
        System.out.println("[autor99]  reduce(autor99)   -> " + (a99 ? "OK" : "Error"));

        return d && a1 && a2 && a3 && a99;
    }

    @Override
    public String toString() {
        return this.datos.toString();
    }

    public static void main(String[] args) {
        GestionArticulos gestion = new GestionArticulos();
        gestion.add("autor01", "articulo01", "w01", "w02", "w03");
        gestion.add("autor01", "articulo02", "w03", "w02", "w01");
        gestion.add("autor01", "articulo03", "w01", "w02", "w04", "w01");
        gestion.add("autor02", "articulo04", "w01", "w02", "w03");
        gestion.add("autor02", "articulo05", "w01", "w02", "w03", "w01");
        gestion.add("autor03", "articulo06", "w03", "w03", "w03");

        System.out.println("datos           -> " + gestion);
        System.out.println("reduce(autor01) -> " + gestion.reduce("autor01"));
        System.out.println("reduce(autor02) -> " + gestion.reduce("autor02"));
        System.out.println("reduce(autor03) -> " + gestion.reduce("autor03"));
        System.out.println("reduce(autor99) -> " + gestion.reduce("autor99"));
        System.out.println();
        System.out.println(gestion.check() ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
    }
}