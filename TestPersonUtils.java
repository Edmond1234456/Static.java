public class TestPersonUtils {
    public static void main(String[] args) {
        Person[] people = {
                new Person("Anna", 30),
                new Person("David", 45),
                new Person("Sona", 28)
        };
        Person oldest = PersonUtils.findOldest(people);
        System.out.println("Oldest: " + oldest.name);
    }
}