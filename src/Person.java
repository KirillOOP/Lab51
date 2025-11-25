public class Person {
    private String surname;
    private String name;
    private int age;

    // - конструтор
    public Person(String surname, String name, int age) {
        this.surname = surname;
        this.name = name;
        this.age = age;
    }

    // геттери і сеттери
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // printInfo
    public String printInfo() {
        return "Людина " + surname + " " + name + ", вік: " + age;
    }
}

