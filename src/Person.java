public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this.id = idGenerator;
        idGenerator = idGenerator + 1;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this.id = idGenerator;
        idGenerator = idGenerator + 1;
        if (isValidName(name)) {
            this.name = name.trim();
        } else {
            this.name = "Unknown";
        }
        if (isValidAge(age)) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    private boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    private boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    String getDirectoryLabel() {
        return "ID #" + id + " - " + name;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person [ID=" + id + ", Name=" + name + ", Age=" + age + "]";
    }
}
