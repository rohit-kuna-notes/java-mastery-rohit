package objects;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

class EmployeeV3 {
    int id;
    String name;

    public EmployeeV3(int id, String name) {
        this.id=id;
        this.name=name;
    }

    // return type is boolean, int is for compareTo
    @Override
    public boolean equals(Object obj) { // param is Object as we are overriding Object class's inbuilt method
        if(obj==null || obj.getClass()!=this.getClass()){
            return false;
        }
        EmployeeV3 emp = (EmployeeV3) obj;

        return emp.id==this.id && Objects.equals(emp.name,this.name);
    }

    // hashCode returns an int, so return type is int
    @Override 
    public int hashCode() { // doesn't take any params
        return Objects.hash(id,name); // provide all props it takes ...args i.e. multiple args and performs hashing on that array
        // Generates a hash code for a sequence of input values
    }
}

public class HashEqualsTestV3 {
    public static void main(String[] args) {
        EmployeeV3 emp1 = new EmployeeV3(1,"Ram");
        EmployeeV3 emp2 = new EmployeeV3(1, "Ram");

        EmployeeV3 emp3 = new EmployeeV3(2,"Nitesh");

        System.out.println(Objects.equals(emp1, emp2)); // Now we get it as true

        // Now let's create set
        Set<EmployeeV3> empSet = new HashSet<>();
        empSet.addAll(List.of(emp1,emp2,emp3)); 

        System.out.println(empSet.size()); // 2 -> this time we got 2, correctly
    }
}
