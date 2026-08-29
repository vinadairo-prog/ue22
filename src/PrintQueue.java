import java.util.LinkedList;
import java.util.Queue;

public class PrintQueue {
    private Queue<PrintJob> jobQueue;// Declarar la cola. interfaz Queue!!!!!

    public PrintQueue() {
        this.jobQueue = new LinkedList<>();// OJO AQUÍ! Inicia con LinkedList.
    }

    public void addPrintJob(PrintJob pj) {
        if (pj != null) {
            jobQueue.add(pj);// .add() mete el trabajo al final de la fila
            System.out.println("Job hinzugefügt: " + pj.getDocument());
        }
    }

    public void printNextJob() {

        if (!jobQueue.isEmpty()) { // si hay algo que imprimir
            // .poll() es el método mágico de las colas: 
            // Toma el primer elemento (el que lleva más tiempo esperando), 
            // lo entrega y lo BORRA de la fila.
            PrintJob nextJob = jobQueue.poll();
            System.out.println("Drucke jetzt: " + nextJob.getDocument());
        } else {
            System.out.println("Die Druckerwarteschlange ist leer.");
        }
    }

    public void displayQueue() {
        if (jobQueue.isEmpty()) {
            System.out.println("Die Warteschlange ist momentan leer.");
            return;
        }
        System.out.println("--- Aktuelle Druckaufträge in der Warteschlange ---");
        for (PrintJob pj : jobQueue) {// Podemos iterar sobre una cola igual que con una lista normal
            System.out.println(pj.toString());
        }
    }
}