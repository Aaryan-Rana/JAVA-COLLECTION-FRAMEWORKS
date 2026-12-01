import java.util.HashSet;
import java.util.Set;

public class SetHashset{
    public static void main(String[] args) {
        Set<String> courses = new HashSet<>();

        System.out.println(courses.add("JAVA"));
        System.out.println(courses.add("PYTHON"));
        System.out.println(courses.add("JAVA"));
        System.out.println("Set: "+courses);
        System.out.println("Contains JAVA? "+courses.contains("JAVA"));
        System.out.println("Count: "+courses.size());

    }

}