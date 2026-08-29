import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        testAufgabe1();
        testAufgabe2();
        testAufgabe3();
    }

    public static void testAufgabe1(){
        // Crear las Matryoshkas más pequeñas (Subjects)
        Subject mathe = new Subject("Mathematik");
        Subject programmieren = new Subject("Programmieren Java");
        Subject datenbanken = new Subject("Datenbanken");

        // Crear los Estudiantes
        Student student1 = new Student("Adair", 1001);
        Student student2 = new Student("Mario", 1002);
        Student student3 = new Student("Jerusha", 1003);

        // Añadir notas a los estudiantes

        student1.addNote(mathe, 2.0);
        student1.addNote(programmieren, 4.0);

        student2.addNote(mathe, 2.5);
        student2.addNote(programmieren, 2.0);

        student3.addNote(programmieren, 1.5);
        student3.addNote(datenbanken, 1.5);

        //  Crear el Manager (Matryoshka gigante)
        StudentManagement management = new StudentManagement();

        //  Añadir estudiantes al manager (ordenados por el TreeMap)
        management.addStudent(student2, "Informatik");
        management.addStudent(student1, "Anwendungsentwicklung");
        management.addStudent(student3, "Webdesign");


        management.printStudents();

        System.out.println("\n--- Test: updateNote ---");
        // Actualiza una nota, updateNote saca a Mario y lo vuelve a meter para reordenarlo.
        management.updateNote(student2, mathe, 1.0);
        management.printStudents();

        System.out.println("\n--- Test: Matrikelnummer ---");
        Student gefunden = management.findStudentByMatrikelnummer(1001);
        if (gefunden != null) {
            System.out.println("Gefunden: " + gefunden.getName());
        }
    }
    public static void testAufgabe2() {
        PrintQueue queue = new PrintQueue();
        // Creamos los trabajos de impresión
        PrintJob job1 = new PrintJob("Tickets_Krakow.pdf");
        PrintJob job2 = new PrintJob("Projekt_Aurora_Layout.css");
        PrintJob job3 = new PrintJob("Notenblatt_Gesang.pdf");

        // Los forma en la cola (FIFO: el primero en entrar es job1)
        queue.addPrintJob(job1);
        queue.addPrintJob(job2);
        queue.addPrintJob(job3);

        queue.displayQueue(); // Muestra los 3 trabajos

        System.out.println("\n--- Druckvorgang startet ---");
        //  Imprimimos los dos primeros
        queue.printNextJob(); // Imprime y saca Tickets_Krakow
        queue.printNextJob(); // Imprime y saca Projekt_Aurora

        System.out.println("\n");
        queue.displayQueue(); // Solo queda Notenblatt_Gesang?
    }

    public static void testAufgabe3() {
        String text = "Java ist die aller, aller, aller beste Programmiersprache.";
        zaehleWoerter(text);
    }

    public static void zaehleWoerter(String text) {
        if (text == null || text.isBlank()) {
            System.out.println("Der Text ist leer.");
            return;
        }

        // Limpiar el texto
        // Reemplaza comas y  puntos por "nada" para que "aller," y "aller" sean lo mismo.
        // También convertimos todo a minúsculas (.toLowerCase()) p evitar falsos positivos...
        String textCleaned = text.replace(",", "").replace(".", "").toLowerCase();

        // Dividir la frase en palabras sueltas
        // .split(" ") como en Python
        String[] woerter = textCleaned.split(" ");

        // Crear Diccionario (Map)
        // La Clave (Key) es la palabra en sí. El Valor (Value) es la cantidad de veces que aparece.
        Map<String, Integer> wordCountMap = new HashMap<>();
        // Contar iterando sobre el Array
        for (String wort : woerter) {
            // Verifica si la palabra ya está en registro
            if (wordCountMap.containsKey(wort)) {
                // Si ya existe, mira cuántas veces cuenta...
                int aktuelleAnzahl = wordCountMap.get(wort);
                // ...y la vuelve a guardar sumándole 1
                wordCountMap.put(wort, aktuelleAnzahl + 1);
            } else {
                // Si es la primera vez que la ve, la registra con un 1
                wordCountMap.put(wort, 1);
            }
        }

        System.out.println("Häufigkeit der Wörter:");
        // Usa .entrySet() para iterar sobre los pares de Clave-Valor (Palabra - Número)
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " mal");
        }
    }
}