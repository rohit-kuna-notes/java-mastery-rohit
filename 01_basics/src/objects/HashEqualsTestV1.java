package objects;

class EmployeeV1 {
    private int id;
    private String name;

    public EmployeeV1(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class HashEqualsTestV1 {
    public static void main(String[] args) {
        EmployeeV1 emp1 = new EmployeeV1(1, "Ram");
        EmployeeV1 emp2 = new EmployeeV1(1, "Ram");
        EmployeeV1 emp3 = new EmployeeV1(3, "Nitesh");
        
        System.out.println(emp1.equals(emp3)); // false

        System.out.println(emp1.equals(emp2)); // false as we have initialized it with new keyword

        // To make them equal we need to Override equals and hashcode functions
        
    }
}