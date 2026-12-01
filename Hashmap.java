import java.util.HashMap;
import java.util.Map;
public class Hashmap {
    public static void main(String[] args) {
        Map<Integer,String> Students = new HashMap<>();
        Students.put(1,"Alok");
        Students.put(2,"Aaryan");
        Students.put(3,"Rohan");
        Students.put(3,"Ravi"); //REPLACES Rohan

        System.out.println(Students.get(1));
        System.out.println(Students.containsKey(2));
        System.out.println(Students.size());

        for(Map.Entry<Integer,String> entry : Students.entrySet()){
            System.out.println(entry.getKey() + "-->"+entry.getValue());
        }
    }
}
