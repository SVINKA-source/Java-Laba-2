public class Person {
    private String name;
    private int height;

    public Person() {
        this("Без имени", 0);
    }

    public Person(String name, int height) {
        this.name = (name == null || name.isBlank()) ? "Без имени" : name.trim();
        this.height = Math.max(0, height);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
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
        return name + ", рост: " + height;
    }
}