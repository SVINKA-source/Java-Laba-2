public class NamedPerson {
    private FullName fullName;
    private int height;

    public NamedPerson() {
        this(new FullName(), 0);
    }

    public NamedPerson(FullName fullName, int height) {
        this.fullName = (fullName != null) ? fullName : new FullName();
        this.height = Math.max(0, height);
    }

    public FullName getFullName() {
        return fullName;
    }

    public void setFullName(FullName fullName) {
        if (fullName != null) {
            this.fullName = fullName;
        }
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height >= 0) {
            this.height = height;
        }
    }

    @Override
    public String toString() {
        return fullName.toString() + ", рост: " + height;
    }
}