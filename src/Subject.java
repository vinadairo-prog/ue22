public class Subject {
    private String name;

    public Subject(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            this.name = "Unbekanntes Fach";
        }
    }

    @Override
    public String toString() {
        return "Subject{name='" + name + "'}";
    }
}