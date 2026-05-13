public class Pet {

    private final String name;

    private boolean clean;

    public Pet(final String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }

        this.name = name;

        this.clean = false;
    }

    public void clean() {
        this.clean = true;
    }

    public void makeDirty() {
        this.clean = false;
    }

    public String getName() {
        return name;
    }

    public boolean isClean() {
        return clean;
    }

    @Override
    public String toString() {
        return "Pet{name='" + name + "', clean=" + clean + "}";
    }
}