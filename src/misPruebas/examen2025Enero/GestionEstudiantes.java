package misPruebas.examen2025Enero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;

public class GestionEstudiantes implements Iterable<Entry<Estudiante, TreeMap<Estudiante, Integer>>> {
    private final String centroId;
    private final TreeMap<String, Asignatura> asignaturasOfertadas = new TreeMap<>();
    private final TreeMap<Estudiante, Estudiante> estudiantesMatriculados = new TreeMap<>();
    protected final TreeMap<Estudiante, TreeMap<Asignatura, ArrayList<Double>>> datos = new TreeMap<>();

    private int edad = 10;
    public GestionEstudiantes(String centroId) {
        this.centroId = centroId;
    }

    public void add(Estudiante estudiante, Asignatura asignatura, Double... notas) {
        this.estudiantesMatriculados.putIfAbsent(estudiante, estudiante);
        this.asignaturasOfertadas.putIfAbsent(asignatura.getAsignaturaId(), asignatura);

        TreeMap<Asignatura, ArrayList<Double>> asignaturas = this.datos.get(estudiante);
        if (asignaturas == null) {
            this.datos.put(estudiante, asignaturas = new TreeMap<>());
        }
        ArrayList<Double> listaNotas = asignaturas.get(asignatura);
        if (listaNotas == null) {
            asignaturas.put(asignatura, listaNotas = new ArrayList<>());
        }
        for (Double nota : notas) {
            listaNotas.add(nota);
        }
    }

    public TreeSet<Estudiante> intersect(TreeSet<Estudiante> set01, TreeSet<Estudiante> set02) {
        TreeSet<Estudiante> result = new TreeSet<>(set01);
        result.retainAll(set02);
        return result;
    }

    // =========================================================================
    // APARTADO (a): TODO - Rellenar respetando la restricción del examen
    // =========================================================================
    //   TreeMap<Estudiante, TreeMap<Asignatura, ArrayList<Double>>> datos = new TreeMap<>();
    public TreeMap<Asignatura, TreeSet<Estudiante>> getAsignaturasEstudiantes() {
        TreeMap<Asignatura, TreeSet<Estudiante>> result = new TreeMap<>();
        for(var estudiante: this.datos.entrySet()){
            for(var asingatura : estudiante.getValue().keySet()){
               TreeSet<Estudiante> resultEstudiante = result.get(asingatura);
               if(resultEstudiante==null) {
                   resultEstudiante = new TreeSet<>();
                   result.put(asingatura, resultEstudiante);
               }
                resultEstudiante.add(estudiante.getKey());


            }


            System.out.println(edad);

        }
        // ... Como máximo 1 variable local más


        return result;
    }

    // =========================================================================
    // APARTADO (b): TODO - Rellenar respetando las restricciones del examen
    // =========================================================================
    //TreeMap<Estudiante, TreeMap<Asignatura, ArrayList<Double>>> datos = new TreeMap<>();

    public TreeMap<Asignatura, TreeMap<Asignatura, Integer>> getRelacionAsignaturas() {
        TreeMap<Asignatura, TreeMap<Asignatura, Integer>> result = new TreeMap<>();
        TreeMap<Asignatura, TreeSet<Estudiante>> aux = null; // <-- Sustituir null por la llamada adecuada
        aux= getAsignaturasEstudiantes(); // como anteriormente hemos hecho presiamente el aux asociar asignaturas a estudiantes, pues usamos el metodo y ya no tenemos que volver a hacerlo
        for (var aux1: aux.entrySet()){  // hacemos un primer bucle para sacar 1 asingatura
            for (var aux2 : aux.entrySet()){ // otro bucle para una segunda asignatura
                /*
                // como estamos comparando un asignatuara que es un tipo de objeto que hemos creado
                tednremos que hacer uso del compareTo  si da 0 o > que 0 continue lo ignoramos querradecir que es igual
                 */
                if(aux1.getKey().compareTo(aux2.getKey())>=0) continue;
                int numComunes= this.intersect(aux1.getValue(), aux2.getValue()).size(); // a continuacion sacamos los alumnos en comun
                if(numComunes==0) continue; // lo mismo si los alumnos en comun son 0 lo ignoramos


                // bloque de i -> j
                var relaciones = result.get(aux1.getKey()); // rescatamos la asingatura
                /*
                Si la relaciones es null eso quiere decir que el get no a encontrado a la asignatura en el result
                por lo que no esta, asi que crearemos en realaciones un new treemap
                 */
                if(relaciones==null) {
                    relaciones= new TreeMap<>();
                    // hareos un put en result si no ha encontado la relacion
                    result.put(aux1.getKey(),relaciones);
                }
                // haremos un put en relaciones si ha enncotrado la relacion
                relaciones.put(aux2.getKey(), numComunes);
                // Bloque de j -> i
                relaciones = result.get(aux2.getKey()); // rescatamos la asingatura

                if(relaciones==null) {
                    relaciones= new TreeMap<>();
                    // hareos un put en result si no ha encontado la relacion
                    result.put(aux2.getKey(),relaciones);
                }
                // haremos un put en relaciones si ha enncotrado la relacion
                relaciones.put(aux1.getKey(), numComunes);









            }
        }






        // ... Como máximo 2 variables locales más
        // ... Haz uso del método intersect() ya implementado
        // ... Calcula solo cuando asignatura_i < asignatura_j y guarda (i, j, w) y (j, i, w) si w > 0

        return result;
    }

    public Network<Asignatura> toNetwork() {
        Network<Asignatura> result = new Network<>();
        result.setDirected(false); // Grafo no dirigido
        for (Entry<Asignatura, TreeMap<Asignatura, Integer>> entry01 : this.getRelacionAsignaturas().entrySet()) {
            result.addVertex(entry01.getKey());
            for (Entry<Asignatura, Integer> entry02 : entry01.getValue().entrySet()) {
                result.addVertex(entry02.getKey());
                result.addEdge(entry01.getKey(), entry02.getKey(), 1. / entry02.getValue());
            }
        }
        return result;
    }

    public boolean check() {
        String esperadoA = "{EDA1=[Garcia Ana, Lopez Luis, Martinez Marta, Perez Pedro], "
                + "FP=[Garcia Ana, Lopez Luis], "
                + "IA=[Garcia Ana, Lopez Luis, Martinez Marta], "
                + "REDES=[Ruiz Rosa], "
                + "SO=[Martinez Marta, Perez Pedro]}";

        String esperadoB = "{EDA1={FP=2, IA=3, SO=2}, "
                + "FP={EDA1=2, IA=2}, "
                + "IA={EDA1=3, FP=2, SO=1}, "
                + "SO={EDA1=2, IA=1}}";

        boolean a = this.getAsignaturasEstudiantes().toString().equals(esperadoA);
        boolean b = this.getRelacionAsignaturas().toString().equals(esperadoB);

        System.out.println("[a] getAsignaturasEstudiantes -> " + (a ? "OK" : "Error"));
        System.out.println("[b] getRelacionAsignaturas    -> " + (b ? "OK" : "Error"));
        return a && b;
    }

    public String getCentroId() {
        return this.centroId;
    }

    @Override
    public String toString() {
        return this.datos.toString();
    }

    @Override
    public Iterator<Entry<Estudiante, TreeMap<Estudiante, Integer>>> iterator() {
        return Collections.emptyIterator();
    }

    public static void main(String[] args) {
        GestionEstudiantes gestion = new GestionEstudiantes("ESI");

        Estudiante e1 = new Estudiante("Garcia", "Ana");
        Estudiante e2 = new Estudiante("Lopez", "Luis");
        Estudiante e3 = new Estudiante("Martinez", "Marta");
        Estudiante e4 = new Estudiante("Perez", "Pedro");
        Estudiante e5 = new Estudiante("Ruiz", "Rosa");

        Asignatura eda1 = new Asignatura("EDA1", 1);
        Asignatura fp = new Asignatura("FP", 1);
        Asignatura ia = new Asignatura("IA", 2);
        Asignatura so = new Asignatura("SO", 2);
        Asignatura redes = new Asignatura("REDES", 2);

        gestion.add(e1, eda1, 7.5, 8.0);
        gestion.add(e1, fp, 6.0);
        gestion.add(e1, ia, 9.0);
        gestion.add(e1, eda1, 8.5); // Mismo alumno y asignatura (no debe duplicarse)

        gestion.add(e2, eda1, 5.5);
        gestion.add(e2, fp, 7.0);
        gestion.add(e2, ia, 6.5);

        gestion.add(e3, eda1, 8.0);
        gestion.add(e3, ia, 7.0);
        gestion.add(e3, so, 7.5);

        gestion.add(e4, eda1, 6.0);
        gestion.add(e4, so, 8.0);

        gestion.add(e5, redes, 9.5); // Asignatura aislada (0 alumnos en común con las demás)

        System.out.println("datos                   -> " + gestion);
        System.out.println("asignaturasEstudiantes  -> " + gestion.getAsignaturasEstudiantes());
        System.out.println("relacionAsignaturas     -> " + gestion.getRelacionAsignaturas());
        System.out.println("toNetwork               -> " + gestion.toNetwork());
        System.out.println();
        System.out.println(gestion.check() ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
    }
}

class Estudiante implements Comparable<Estudiante> {
    private final String apellido;
    private final String nombre;
    private String telefono;
    private String direccion;

    public Estudiante(String apellido, String nombre) {
        this.apellido = apellido;
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreApellidos() {
        return this.nombre + " " + this.apellido;
    }

    public void clear() {
        this.telefono = null;
        this.direccion = null;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.apellido, this.nombre);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Estudiante)) return false;
        Estudiante o = (Estudiante) other;
        return this.apellido.equals(o.apellido) && this.nombre.equals(o.nombre);
    }

    @Override
    public String toString() {
        return this.apellido + " " + this.nombre;
    }

    @Override
    public int compareTo(Estudiante other) {
        int cmp = this.apellido.compareTo(other.apellido);
        return cmp != 0 ? cmp : this.nombre.compareTo(other.nombre);
    }
}

class Asignatura implements Comparable<Asignatura> {
    private final String asignaturaId;
    private final int cuatrimestre;
    private final ArrayList<String> docentesId = new ArrayList<>();
    private final ArrayList<Integer> valoraciones = new ArrayList<>();

    public Asignatura(String asignaturaId, int cuatrimestre) {
        this.asignaturaId = asignaturaId;
        this.cuatrimestre = cuatrimestre;
    }

    public Asignatura(String asignaturaId) {
        this(asignaturaId, 0);
    }

    public int getCuatrimestre() {
        return this.cuatrimestre;
    }

    public String getAsignaturaId() {
        return this.asignaturaId;
    }

    public void addDocentes(String... docentesId) {
        Collections.addAll(this.docentesId, docentesId);
    }

    public void addValoraciones(Integer... valoraciones) {
        Collections.addAll(this.valoraciones, valoraciones);
    }

    public int getValoracionMaxima() {
        return this.valoraciones.isEmpty() ? 0 : Collections.max(this.valoraciones);
    }

    public boolean esDocente(String docenteId) {
        return this.docentesId.contains(docenteId);
    }

    public ArrayList<String> getDocentes(Comparator<String> comp) {
        ArrayList<String> copy = new ArrayList<>(this.docentesId);
        copy.sort(comp);
        return copy;
    }

    public void clear() {
        this.docentesId.clear();
        this.valoraciones.clear();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.asignaturaId);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Asignatura)) return false;
        Asignatura o = (Asignatura) other;
        return this.asignaturaId.equals(o.asignaturaId);
    }

    @Override
    public String toString() {
        return this.asignaturaId;
    }

    @Override
    public int compareTo(Asignatura other) {
        return this.asignaturaId.compareTo(other.asignaturaId);
    }
}

class Network<T extends Comparable<T>> {
    private boolean directed = false;
    private final TreeMap<T, TreeMap<T, Double>> adjacencyMap = new TreeMap<>();

    public void setDirected(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(T vertex) {
        this.adjacencyMap.putIfAbsent(vertex, new TreeMap<>());
    }

    public void addEdge(T v1, T v2, double weight) {
        this.addVertex(v1);
        this.addVertex(v2);
        this.adjacencyMap.get(v1).put(v2, weight);
        if (!this.directed) {
            this.adjacencyMap.get(v2).put(v1, weight);
        }
    }

    @Override
    public String toString() {
        return this.adjacencyMap.toString();
    }
}