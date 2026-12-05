package objects;

public class DataTypesEqualsTest {
    public static void main(String[] args) {

        // String
        String name1 = "Elio";
        String name2 = "Elio";
        String name3 = new String("Elio");

        // == is used to check if objects point to same reference address as variable stores address (primitive)
        System.out.println(name1==name2); // true as both point to same reference
        System.out.println(name1==name3); // false as we used new keyword to create string in name3

        // Objects.equals(a1,a2) or a1.equals(a2) // is value equality check
        System.out.println(name1.equals(name2)); // true as value is same
        System.out.println(name1.equals(name3)); // true as value is same

        // Primitive vs Wrapper
        // Primitive eg. int
        int num1 = 1;
        int num2 = 1;
        // == in case of primitives is directly value equality check
        System.out.println(num1==num2);

        // Wrapper classes
        Integer num3 = 2;
        Integer num4 = new Integer(2);
        System.out.println(num3==num4); // false -> reference check
        System.out.println(num3.equals(num4)); // true -> value check happens

    }
}
