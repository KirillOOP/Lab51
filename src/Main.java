public class Main {
    public static void main(String[] args) {
        // реалізація 4 завд.
        Person[] people = new Person[4];

        // заповненя масиву
        people[0] = new Person("Шевченко", "Тарас", 47);
        people[1] = new Student("Іванов", "Іван", 19, "КН-21", 12345);
        people[2] = new Lecturer("Петров", "Петро", 40, "Комп'ютерних Наук", 15000.50);
        people[3] = new Student("Сидорова", "Анна", 20, "КН-22", 67890);

        // завд. 5 цикл та виведення інформації
        System.out.println("--- Інформація про людей ---");

        for (Person p : people) {
            System.out.println(p.printInfo());
        }
    }
}