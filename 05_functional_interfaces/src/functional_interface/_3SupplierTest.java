package functional_interface;

import java.util.Optional;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class _3SupplierTest {
    public static void main(String[] args) {
        // Supplier<R> only returns

        // return "success" string
        Supplier<String> sup1 = ()->"success";

        // get random
        Supplier<String> getRandomUUID = ()->UUID.randomUUID().toString();

        // throw exceptions
        Optional<String> user = Optional.empty(); // setup code
        String name = user.orElseThrow(() -> new IllegalStateException("User not found"));

        // Primitive
        BooleanSupplier getTrue = ()->true;
    }
}
