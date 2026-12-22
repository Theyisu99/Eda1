package misPruebas.examen2024Enero;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import misPruebas.auxiliar.*;

public class GestionArticulosPar {
    private final AVLTree<Par<String, AVLTree<Par<String, AVLTree<String>>>>> data;

    public GestionArticulosPar() {
        this.data = new AVLTree<>();
    }

    public void add(String clave01, String clave02, String... palabras) {
        // 1. Buscar o insertar clave01 (autor)
        Par<String, AVLTree<Par<String, AVLTree<String>>>> parAutor =
                new Par<>(clave01, new AVLTree<>());
        Par<String, AVLTree<Par<String, AVLTree<String>>>> autorExistente =
                this.data.find(parAutor);

        if (autorExistente == null) {
            this.data.add(parAutor);
        } else {
            parAutor = autorExistente;
        }

        // 2. Buscar o insertar clave02 (artículo) dentro del árbol del autor
        AVLTree<Par<String, AVLTree<String>>> articulos = parAutor.getValue();
        Par<String, AVLTree<String>> parArticulo =
                new Par<>(clave02, new AVLTree<>());
        Par<String, AVLTree<String>> articuloExistente =
                articulos.find(parArticulo);

        if (articuloExistente == null) {
            articulos.add(parArticulo);
        } else {
            parArticulo = articuloExistente;
        }

        // 3. Insertar palabras (el AVL mantiene el orden y descarta duplicados)
        AVLTree<String> arbolPalabras = parArticulo.getValue();
        for (String palabra : palabras) {
            arbolPalabras.add(palabra);
        }
    }
                            //autor             //articulo          //palabra
 //    private final AVLTree<Par<String, AVLTree<Par<String, AVLTree<String>>>>> data;
    public ArrayList<Par<String, ArrayList<Par<String, ArrayList<String>>>>> converter() {
        //
        ArrayList<Par<String, ArrayList<Par<String, ArrayList<String>>>>> result = new ArrayList<>();
        for (var autor : this.data){
            ArrayList<Par<String, ArrayList<String>>>  ArraylistAuxArticulo= new ArrayList<>();
            for(var articulo : autor.getValue()){
                ArrayList<String> ArraylistAuxPalabra = new ArrayList<>();

                for(String palabra :articulo.getValue()){
                    ArraylistAuxPalabra.add(palabra);




                }
                ArraylistAuxArticulo.add(new Par<>(articulo.getKey(), ArraylistAuxPalabra));



            }
            result.add(new Par<>(autor.getKey(), ArraylistAuxArticulo));
        }




        return result;
    }

    @Override
    public String toString() {
        return this.data.toString();
    }

    public static void main(String[] args) {
        GestionArticulosPar gestion = new GestionArticulosPar();
        gestion.add("autor01", "articulo01", "w01", "w02", "w03");
        gestion.add("autor01", "articulo02", "w03", "w02", "w01");
        gestion.add("autor01", "articulo03", "w01", "w02", "w04", "w01");
        gestion.add("autor02", "articulo04", "w01", "w02", "w03");
        gestion.add("autor02", "articulo05", "w01", "w02", "w03", "w01");
        gestion.add("autor03", "articulo06", "w03", "w03", "w03");

        System.out.println(gestion.toString().equals(gestion.converter().toString()) ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
    }
}