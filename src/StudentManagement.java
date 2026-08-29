import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class StudentManagement {

    // El mapa vincula un Estudiante (Clave) con su Programa de estudios (Valor)
    private SortedMap<Student, String> studentMap;

    public StudentManagement() {
        // TreeMap es la implementación oficial de Java para un SortedMap. Ordena automáticamente
        this.studentMap = new TreeMap<>();
    }

    public void addStudent(Student s, String programm) {
        if (s != null && programm != null && !programm.isBlank()) {
            // .put() añade al estudiante y su carrera. Al ser un TreeMap,se acomoda solo en el orden correcto.
            studentMap.put(s, programm);
        }
    }

    public void updateNote(Student student, Subject sub, double newNote) {
        // ¡OJO ACÁ!!! Como el estudiante está ordenado por sus notas, si le cambio
        // una nota, su promedio cambia, y debe moverse de lugar en la lista.
        // Para no corromper el mapa, primero sacamos al estudiante, actualizamos la nota, y lo volvemos a meter.
        if (studentMap.containsKey(student)) {
            String programm = studentMap.remove(student); // Saca al estudiante y guarda su carrera
            student.addNote(sub, newNote);                // Actualiza su nota
            studentMap.put(student, programm);            // Lo vuelve a meter (se reordena automáticamente)
        } else {
            System.out.println("Student nicht gefunden.");
        }
    }

    public Student findStudentByMatrikelnummer(int matrikelnummer) {
        // .keySet() da solo la lista de las Claves (los Estudiantes)
        for (Student s : studentMap.keySet()) {
            if (s.getMatrikelnummer() == matrikelnummer) {
                return s; // Encontrar y devolver
            }
        }
        return null; // Si termina de buscar y no está, devuelve null
    }

    public void printStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("Keine Studenten im System.");
            return;
        }
        System.out.println("--- Studentenliste (Sortiert nach Durchschnittsnote) ---");
        // Iteramos sobre las entradas del mapa (entrySet). Cada Entry tiene su Key (Student) y su Value (Programa)
        for (Map.Entry<Student, String> entry : studentMap.entrySet()) {
            Student s = entry.getKey();
            String programm = entry.getValue();
            System.out.println(s.toString() + " | Studiengang: " + programm);
        }
    }
}