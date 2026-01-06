public class Actor extends Person {
    private int height;

    public Actor(String name, String surname, gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Actor)) return false;
        Actor other = (Actor) obj;
        return name.equals(other.name)
                && surname.equals(other.surname)
                && height == other.height;
    }
}
