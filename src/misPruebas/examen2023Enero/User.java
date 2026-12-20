package misPruebas.examen2023Enero;

import java.util.ArrayList;
import java.util.Iterator;

public class User implements Comparable<User>, Iterable<String> {
	private String userID;
							//Dispositivo 		//Palabars
	private MySimpleBSTree<Pair<String, ArrayList<String>>> dispositivos;

	public User(String userID) {
		this.userID = userID;
		this.dispositivos = new MySimpleBSTree<>();
	}

	public void clear() {
		// TODO: vaciar el árbol de dispositivos (opcional para este ejercicio)
	}

	public void add(String dispositivoID, String... palabras) {
		Pair<String, ArrayList<String>> parAux = this.dispositivos.find(new Pair<>(dispositivoID, null));
		if(parAux==null) {
			this.dispositivos.add(parAux =new Pair<String, ArrayList<String>>(dispositivoID, new ArrayList<>()));
			
		}
		for(var palabra : palabras) {
			if(!parAux.getValue().contains(palabra)) {
				parAux.getValue().add(palabra);
			}
		}
		
		// 1 única variable local
		// TODO: desarrolla aquí tu solución (sin permitir palabras repetidas)
	}

	@Override
	public String toString() {
		return this.userID + "=<" + this.dispositivos.toString() + ">";
	}

	@Override
	public boolean equals(Object o) {
		// TODO: opcional para este ejercicio
		return false;
	}

	@Override
	public int compareTo(User o) {
		// TODO: opcional para este ejercicio
		return 0;
	}

	@Override
	public Iterator<String> iterator() {
		// TODO: opcional para este ejercicio
		return null;
	}

	public boolean check() {
		String esperado = "user01=<dev01 <[w01, w02]> dev02 <[w01, w02]> dev03 <[w01, w02]> >";
		return this.toString().equals(esperado);
	}

	public static void main(String[] args) {
		User user = new User("user01");
		user.add("dev01", "w01", "w02", "w01", "w02");
		user.add("dev01", "w01", "w02", "w01");
		user.add("dev02", "w01", "w01", "w02");
		user.add("dev02", "w01", "w02", "w02");
		user.add("dev03", "w01", "w01", "w01");
		user.add("dev03", "w02", "w02", "w02");

		System.out.println(user);
		System.out.println(user.check() ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
	}
}