package misPruebas.practicaExamen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;

public class ModificacionGestionEstudiantes {
    private final String centroId;
    private final TreeMap<String, Asignatura> asignaturasOfertadas = new TreeMap<>();
    private final TreeMap<Estudiante, Estudiante> estudiantesMatriculados = new TreeMap<>();
    protected final TreeMap<Estudiante, TreeMap<Asignatura, ArrayList<Double>>> datos = new TreeMap<>();

    public ModificacionGestionEstudiantes(String centroId) {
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

    public TreeSet<Asignatura> intersectAsignaturas(TreeSet<Asignatura> set01, TreeSet<Asignatura> set02) {
        TreeSet<Asignatura> result = new TreeSet<>(set01);
        result.retainAll(set02);
        return result;
    }

    // =========================================================================
    // APARTADO (a): TODO - Asignaturas aprobadas por estudiante (media >= 5.0)
    // =========================================================================
    // Restricciones:
    //  - Si un estudiante no tiene ninguna asignatura aprobada, NO debe aparecer en result.
    //  - Si una lista de notas está vacía, no cuenta como aprobada (evita división por 0).
    //  - Como máximo 2 variables locales más (además de result y las variables de los for).
    //TreeMap<Estudiante, TreeMap<Asignatura, ArrayList<Double>>>
    public TreeMap<Estudiante, TreeSet<Asignatura>> getAsignaturasAprobadas() {
        TreeMap<Estudiante, TreeSet<Asignatura>> result = new TreeMap<>();
        for(var estudiante : this.datos.entrySet()){
            if(estudiante.getValue()==null || estudiante.getValue().isEmpty()) continue;
         TreeSet<Asignatura> estuduateCurr = new TreeSet<>();

            for(var asignatura :estudiante.getValue().entrySet()){
                if(asignatura.getValue()==null||asignatura.getValue().isEmpty()) continue;
                 double media=0;
                for(double nota : asignatura.getValue()){
                    media += nota;
                }
                media = media/asignatura.getValue().size();
                if(media>= 5)
                    estuduateCurr.add(asignatura.getKey());
            }
            if(!estuduateCurr.isEmpty())
            result.put(estudiante.getKey(), estuduateCurr);



        }

        // TODO

        return result;
    }

    // =========================================================================
    // APARTADO (b): TODO - Relación entre estudiantes por aprobadas en común
    // =========================================================================
    // Restricciones:
    //  - Sustituye null por la llamada adecuada (una sola vez).
    //  - Usa intersectAsignaturas().
    //  - Calcula solo cuando estudiante_i < estudiante_j (compareTo).
    //  - Guarda (i, j, w) y (j, i, w) solo si w >= minComunes y w > 0.
    //  - Como máximo 2 variables locales más (además de result, aux y las de los for).
    public TreeMap<Estudiante, TreeMap<Estudiante, Integer>> getRelacionEstudiantes(int minComunes) {
        TreeMap<Estudiante, TreeMap<Estudiante, Integer>> result = new TreeMap<>();
        TreeMap<Estudiante, TreeSet<Asignatura>> aux = null; // <-- Sustituir null

        // TODO

        return result;
    }

    // =========================================================================
    // APARTADO (c): TODO - Pasar la relación a un grafo no dirigido
    // =========================================================================
    // Restricciones:
    //  - Usa getRelacionEstudiantes(minComunes).
    //  - El peso de cada arista debe ser 1.0 / numComunes.
    public Network<Estudiante> toNetworkEstudiantes(int minComunes) {
        Network<Estudiante> result = new Network<>();
        result.setDirected(false);

        // TODO

        return result;
    }

    public boolean check() {
        String esperadoA = "{Alonso Ana=[EDA1, FP, IA, SO], "
                + "Blanco Luis=[EDA1, FP, IA, SO], "
                + "Castro Marta=[EDA1, SO], "
                + "Diaz Pedro=[EDA1, REDES]}";

        String esperadoB2 = "{Alonso Ana={Blanco Luis=4, Castro Marta=2}, "
                + "Blanco Luis={Alonso Ana=4, Castro Marta=2}, "
                + "Castro Marta={Alonso Ana=2, Blanco Luis=2}}";

        String esperadoB3 = "{Alonso Ana={Blanco Luis=4}, "
                + "Blanco Luis={Alonso Ana=4}}";

        String esperadoC2 = "{Alonso Ana={Blanco Luis=0.25, Castro Marta=0.5}, "
                + "Blanco Luis={Alonso Ana=0.25, Castro Marta=0.5}, "
                + "Castro Marta={Alonso Ana=0.5, Blanco Luis=0.5}}";

        boolean a = this.getAsignaturasAprobadas().toString().equals(esperadoA);
        boolean b2 = this.getRelacionEstudiantes(2).toString().equals(esperadoB2);
        boolean b3 = this.getRelacionEstudiantes(3).toString().equals(esperadoB3);
        boolean c2 = this.toNetworkEstudiantes(2).toString().equals(esperadoC2);

        System.out.println("[a]  getAsignaturasAprobadas   -> " + (a ? "OK" : "Error"));
        System.out.println("[b2] getRelacionEstudiantes(2) -> " + (b2 ? "OK" : "Error"));
        System.out.println("[b3] getRelacionEstudiantes(3) -> " + (b3 ? "OK" : "Error"));
        System.out.println("[c2] toNetworkEstudiantes(2)   -> " + (c2 ? "OK" : "Error"));
        return a && b2 && b3 && c2;
    }

    public String getCentroId() {
        return this.centroId;
    }

    @Override
    public String toString() {
        return this.datos.toString();
    }

    public static void main(String[] args) {
        ModificacionGestionEstudiantes gestion = new ModificacionGestionEstudiantes("ESI");

        Estudiante e1 = new Estudiante("Alonso", "Ana");
        Estudiante e2 = new Estudiante("Blanco", "Luis");
        Estudiante e3 = new Estudiante("Castro", "Marta");
        Estudiante e4 = new Estudiante("Diaz", "Pedro");
        Estudiante e5 = new Estudiante("Egea", "Rosa");

        Asignatura eda1 = new Asignatura("EDA1", 1);
        Asignatura fp = new Asignatura("FP", 1);
        Asignatura ia = new Asignatura("IA", 2);
        Asignatura redes = new Asignatura("REDES", 2);
        Asignatura so = new Asignatura("SO", 2);

        // Alonso Ana: EDA1=6.0, FP=5.0, IA=8.0, SO=6.0 (aprueba las 4)
        gestion.add(e1, eda1, 6.0, 4.0);
        gestion.add(e1, eda1, 8.0); // Acumula nota en la misma asignatura
        gestion.add(e1, fp, 5.0);   // Límite exacto aprobado
        gestion.add(e1, ia, 9.0, 7.0);
        gestion.add(e1, so, 5.0, 7.0);

        // Blanco Luis: EDA1=6.0, FP=7.0, IA=5.0, SO=6.0 (aprueba las 4)
        gestion.add(e2, eda1, 5.5, 6.5);
        gestion.add(e2, fp, 7.0);
        gestion.add(e2, ia, 4.0, 6.0); // Límite exacto aprobado
        gestion.add(e2, so, 6.0);

        // Castro Marta: EDA1=8.0, IA=4.25 (suspensa), SO=7.0 (aprueba 2)
        gestion.add(e3, eda1, 8.0);
        gestion.add(e3, ia, 3.0, 5.5);
        gestion.add(e3, so, 8.0, 6.0);

        // Diaz Pedro: EDA1=6.0, FP=3.0 (suspensa), REDES=9.0 (aprueba 2, solo 1 en común con los demás)
        gestion.add(e4, eda1, 6.0);
        gestion.add(e4, fp, 2.0, 4.0);
        gestion.add(e4, redes, 9.0);

        // Egea Rosa: EDA1=3.75, FP=4.9 (suspende todo: no debe salir en el apartado a)
        gestion.add(e5, eda1, 3.0, 4.5);
        gestion.add(e5, fp, 4.9);

        System.out.println("aprobadas      -> " + gestion.getAsignaturasAprobadas());
        System.out.println("relacion(2)    -> " + gestion.getRelacionEstudiantes(2));
        System.out.println("relacion(3)    -> " + gestion.getRelacionEstudiantes(3));
        System.out.println("toNetwork(2)   -> " + gestion.toNetworkEstudiantes(2));
        System.out.println();
        System.out.println(gestion.check() ? "¡¡¡OK!!!" : "¡¡¡Error!!!");
    }
}

class Estudiante implements Comparable<Estudiante> {
    private final String apellido;
    private final String nombre;

    public Estudiante(String apellido, String nombre) {
        this.apellido = apellido;
        this.nombre = nombre;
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

    public Asignatura(String asignaturaId, int cuatrimestre) {
        this.asignaturaId = asignaturaId;
        this.cuatrimestre = cuatrimestre;
    }

    public int getCuatrimestre() {
        return this.cuatrimestre;
    }

    public String getAsignaturaId() {
        return this.asignaturaId;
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