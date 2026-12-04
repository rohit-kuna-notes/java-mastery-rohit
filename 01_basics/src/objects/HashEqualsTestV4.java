package objects;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

record EmployeeV4(int id, String name) {} // introduced in Java 17, has inbuilt equals and hashCode

public class HashEqualsTestV4 {
    public static void main(String[] args){
        EmployeeV4 emp1 = new EmployeeV4(1,"Ram");
        EmployeeV4 emp2 = new EmployeeV4(1, "Ram");

        EmployeeV4 emp3 = new EmployeeV4(2,"Nitesh");

        System.out.println(Objects.equals(emp1, emp2)); // we get it as true

        // Now let's create set
        Set<EmployeeV4> empSet = new HashSet<>();
        empSet.addAll(List.of(emp1,emp2,emp3)); 

        System.out.println(empSet.size()); // 2 -> duplicates not added twice
    }
}

/**
 * ATTENTION 
When Should You Still Override equals() and hashCode() Explicitly in a record?
Even though Java allows you to explicitly override equals() and hashCode() inside a record, you rarely need to—except in three specific cases:

1. Array Components (The Biggest Trap)
A record's generated equals() and hashCode() call Objects.equals() and Objects.hashCode() on each component. For arrays (like int[] or String[]), Object.equals() checks reference identity (==), not array contents:

Java
record Student(String name, int[] scores) {}

Student s1 = new Student("Ram", new int[]{90, 95});
Student s2 = new Student("Ram", new int[]{90, 95});

s1.equals(s2); // FALSE! Because int[] uses reference equality
Fix: Override equals() and hashCode() using Arrays.equals() and Arrays.hashCode() (or use an immutable List<Integer> instead of an array).

2. Ignoring Metadata / Audit Fields
If a record holds extra fields that shouldn't affect logical equality (such as a fetchedAt timestamp or a cached value), override equals() and hashCode() to compare only the business-key components (like id).

3. Case-Insensitive or Normalized Equality
If two records should be considered equal despite formatting differences—for example, new User("Ram@Example.com") equaling new User("ram@example.com")—you must override equals() and hashCode() using equalsIgnoreCase() and toLowerCase(Locale.ROOT).hashCode() (or normalize the string in a compact constructor).
 */