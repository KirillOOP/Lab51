public class Student extends Person {
    private String group;
    private int ticketNumber;

    // конструктор
    public Student(String surname, String name, int age, String group, int ticketNumber) {
        super(surname, name, age); // викликає конструктор базового класу
        this.group = group;
        this.ticketNumber = ticketNumber;
    }

    // геттери і сеттери
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    public int getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(int ticketNumber) { this.ticketNumber = ticketNumber; }

    @Override
    public String printInfo() {
        return "Студент групи " + group + " " + getSurname() + " " + getName() +
                ", вік: " + getAge() + ". Номер студентського квитка: " + ticketNumber;
    }
}