package objects;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

class EmployeeV2 {
    int id;
    String name;

    public EmployeeV2(int id, String name) {
        this.id=id;
        this.name=name;
    }

    // return type is boolean, int is for compareTo
    @Override
    public boolean equals(Object obj) { // param is Object as we are overriding Object class's inbuilt method
        if(obj==null || obj.getClass()!=this.getClass()){
            return false;
        }
        EmployeeV2 emp = (EmployeeV2) obj;

        return emp.id==this.id && Objects.equals(emp.name,this.name);
    }
}

public class HashEqualsTestV2 {
    public static void main(String[] args) {
        EmployeeV2 emp1 = new EmployeeV2(1,"Ram");
        EmployeeV2 emp2 = new EmployeeV2(1, "Ram");

        EmployeeV2 emp3 = new EmployeeV2(2,"Nitesh");

        System.out.println(Objects.equals(emp1, emp2)); // Now we get it as true

        // Then why do we need to override hashcode, or why is hashcode needed
        // where does just equals() overriding fall short

        // Let's create a set
        Set<EmployeeV2> empSet = new HashSet<>();
        empSet.addAll(List.of(emp1,emp2,emp3));
        
        System.out.println(empSet.size()); // 3 -> because the hash is different even though emp1 and emp2 have exact same values

        // Let's next see how to resolve this in HashEqualsTestV4

    }
}
