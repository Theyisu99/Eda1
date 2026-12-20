package misPruebas.examen2023Enero;

import java.util.ArrayList;
import java.util.TreeSet;
import java.util.TreeMap;

public class GestionArticulos2 {
				// autorID	dispositivosID	palabra			frecuencia de palabra 
	private TreeMap<String, TreeMap<String, TreeMap<String, Integer>>> datos = new TreeMap<>();

	public void add(String autorID, String articuloID, String... palabras) {
		var articulos = this.datos.get(autorID);
		if (articulos == null)
			this.datos.put(autorID, articulos = new TreeMap<>());
		var palabrasFrecuencias = articulos.get(articuloID);
		if (palabrasFrecuencias == null)
			articulos.put(articuloID, palabrasFrecuencias = new TreeMap<>());
		for (var palabra : palabras) {
			var frecuencia = palabrasFrecuencias.get(palabra);
			palabrasFrecuencias.put(palabra, frecuencia == null ? 1 : frecuencia + 1);
		}
	}
					//palabra 	// fercuencia total 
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
			//autorId 			//palabras no repetidas
	public TreeMap<String, TreeSet<String>> getPalabras(){
		TreeMap<String, TreeSet<String>> result = new TreeMap<>();
		for(var autor : this.datos.entrySet()) {
			for(var articulos :autor.getValue().values() ) {
				for(var palabra : articulos.keySet()) {
					TreeSet<String> palabraResult= result.get(autor.getKey());
					
					if(palabraResult==null)
						result.put(autor.getKey(), palabraResult =new TreeSet<String>());
					
					palabraResult.add(palabra);
					
					
					
					
				}
				
				
			}
		}
		
		
		return result;
	
	
	}
	public void prueba() {
		TreeSet<String> a = new TreeSet<>();
		
		a.add("juan");
		
		
		TreeSet<String> b = a;
		
		b.add("pedro");
		
		
		a.toString();
		
	}
	public boolean check() {
		boolean a01 = this.getPalabrasAutor("autor01").toString().equals("{w01=4, w02=3, w03=2, w04=1}");
		boolean a02 = this.getPalabrasAutor("autor02").toString().equals("{w01=3, w02=2, w03=2}");
		boolean a03 = this.getPalabrasAutor("autor03").toString().equals("{w03=3}");
		boolean a33 = this.getPalabrasAutor("autor33").toString().equals("{}");
		return a01 && a02 && a03 && a33;
	}

	@Override
	public String toString() {
		return this.datos.toString();
	}

	public static void main(String[] args) {
		GestionArticulos2 gestion = new GestionArticulos2();
		gestion.add("autor01", "articulo01_01", "w01", "w02", "w03");
		gestion.add("autor02", "articulo02_01", "w01", "w02", "w03");
		gestion.add("autor03", "articulo03_01", "w03", "w03", "w03");
		gestion.add("autor01", "articulo01_02", "w01", "w02", "w04", "w01");
		gestion.add("autor02", "articulo02_02", "w01", "w02", "w03", "w01");
		gestion.add("autor01", "articulo01_03", "w03", "w02", "w01");

		System.out.println(gestion.toString());
		System.out.println("autor01 -> " + gestion.getPalabrasAutor("autor01"));
		System.out.println("autor02 -> " + gestion.getPalabrasAutor("autor02"));
		System.out.println("autor03 -> " + gestion.getPalabrasAutor("autor03"));
		System.out.println("autor33 -> " + gestion.getPalabrasAutor("autor33"));
		System.out.println(gestion.check() ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
	}
}