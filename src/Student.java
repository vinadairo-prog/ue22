import java.util.HashMap;
import java.util.Map;

// Al implementar Comparable<Student>, se le dice a Java que esta clase
// tendrá un método compareTo() para saber cómo ordenar a los estudiantes.
public class Student implements Comparable<Student> {

    private String name;
    private int matrikelnummer;
    private Map<Subject, Double> noten; // Un Map vincula una clave (Subject) con un valor (Double para la nota)

    public Student(String name, int matrikelnummer) {
        setName(name);
        setMatrikelnummer(matrikelnummer);
        this.noten = new HashMap<>(); // Inicializa el Map en el constructor
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            this.name = "Unbekannter Student";
        }
    }

    public int getMatrikelnummer() {
        return matrikelnummer;
    }

    public void setMatrikelnummer(int matrikelnummer) {
        if (matrikelnummer > 0) {
            this.matrikelnummer = matrikelnummer;
        } else {
            this.matrikelnummer = 100000; // Un valor por defecto lógico
        }
    }

    public Map<Subject, Double> getNoten() {
        return noten;
    }

    public void addNote(Subject subject, double note) {
        if (subject != null && note >= 1.0 && note <= 5.0) { // .put() añade o actualiza el par clave-valor en el mapa
            noten.put(subject, note);
        } else {
            System.out.println("Ungültiges Fach oder ungültige Note.");
        }
    }

    public double berechneAvgNote() {
        if (noten.isEmpty()) {
            return 0.0; // Evitamos dividir por cero si no hay notas
        }
        double sum = 0;
        for (Double note : noten.values()) { // noten.values() da solo la lista de las notas (los Doubles)
            sum += note;
        }
        return sum / noten.size();
    }

    @Override
    public int compareTo(Student other) {
        // Compara primero por la nota media
        int result = Double.compare(this.berechneAvgNote(), other.berechneAvgNote());
        // Si hay un empate (result == 0), desempata por número de matrícula
        if (result == 0) {
            result = Integer.compare(this.matrikelnummer, other.matrikelnummer);
        }
        return result;
    }

    @Override
    public String toString() {
        // Usa String.format para redondear el promedio a 2 decimales y que se vea limpio
        return "Student{" +
                "name='" + name + '\'' +
                ", matrikelnummer=" + matrikelnummer +
                ", Durchschnittsnote=" + String.format("%.2f", berechneAvgNote()) +
                ", noten=" + noten +
                '}';
    }
}