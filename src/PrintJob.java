public class PrintJob {
    private String document;

    public PrintJob(String document) {
        setDocument(document);
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        if (document != null && !document.isBlank()) {
            this.document = document;
        } else {
            this.document = "Unbekanntes Dokument";
        }
    }

    @Override
    public String toString() {
        return "PrintJob{document='" + document + "'}";
    }
}