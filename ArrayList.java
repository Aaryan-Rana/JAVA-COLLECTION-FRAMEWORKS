import java.util.List;

public class ArrayList {
public static void main(String[] args) {
    List<String> names = new java.util.ArrayList<>();
    names.add("Alok");
    names.add("Aaryan");
    names.add("Aaryan");  //DUPLICATES ARE ALLOWED

    System.out.println(names);
    System.out.println("First: "+names.get(0));
    System.out.println("Size: "+names.size());

    names.set(1,"Rohan");
    names.remove("Aaryan");
    System.out.println("Has Alok? "+names.contains("Alok"));
    System.out.println(names);
}
    
}
