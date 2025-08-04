class PersonUtils {
    public static Person findOldest(Person[] people) {
        Person oldest = people[0];
        for (Person p : people) {
            if (p.age > oldest.age) {
                oldest = p;
            }
        }
        return oldest;
    }
}