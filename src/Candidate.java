public final class Candidate {
    private int id;
    private String name;

    public Candidate(int id, String name) {
        setId(id);
        setName(name);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 1) {
            throw new IllegalArgumentException("Candidate ID must be positive.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Candidate name is required.");
        }
        this.name = name;
    }

    public boolean hasSameId(Candidate other) {
        return id == other.getId();
    }

    @Override
    public String toString() {
        return name + " (ID " + id + ")";
    }
}
