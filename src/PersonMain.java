import java.util.ArrayList;
import java.util.Collections;

public class PersonMain {

    public static void main(String [] args){
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person("Alice",30));
        people.add(new Person("ABob",25));
        people.add(new Person("ACharlie",35));
        System.out.println(people);
        Collections.sort(people,new AgeComparator());
        System.out.println(people);
        Collections.sort(people, new NameComparator());
        System.out.println(people);






    }
}
