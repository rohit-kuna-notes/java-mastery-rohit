package optional_test;

import java.util.Optional;
import java.util.Map;

public class Optional_Test {
    public static void main(String[] args) {
        // Use as Return Type to avoid Null pointer exception
        
        // Set 1 : Creation : needed when a API method return type is Optional and the value you return needs to be wrapped in Optional and returned
        // when never would be null
        Optional<String> opt1 = Optional.of("123abc");

        // when can be nullable
        Optional<String> opt2 = Optional.ofNullable("Kevin");
        Optional<String> opt3 = Optional.ofNullable(null); // returns Optional.empty()

        // when null wrapped
        Optional<String> nullObject = Optional.empty();

        // Now to understand how the caller would further use these created Option we'll have to learn orElse family
        // Set 2 : Usage

        // get() - when it's guaranteed you'd get a non-null value, use carefully if null it throws error and stops code
        opt1.get();

        // orElse(T defaultVal) -> simple default
        Optional<String> getRole = Optional.ofNullable(null);
        String role = getRole.orElse("USER");

        // orElseGet(Supplier<T>) -> do some operation and then return refault value
        String user = findUserFromCache(99).orElseGet(()->{
            System.out.println("Querying from DB");
            return "GUEST";
        });
        
        // orElseThrow()
        String user2 = findUserFromCache(0).orElseThrow(); // throws NoSuchElementException as we passed no supplier similar to get()

        // orElseThrow(Supplier)
        String user3 = findUserFromCache(0).orElseThrow(() ->new IllegalArgumentException());
        String user4 = findUserFromCache(0).orElseThrow(() ->{throw new IllegalArgumentException();}); // ellaborated with throw keyword

        // Set 3 : Checking
        Optional<String> token = Optional.ofNullable("abc123");

        // isEmpty() (11+), isPresent() -> both return boolean
        boolean exists1 = token.isEmpty();
        boolean exists2 = token.isPresent();

        // ifPresent -> takes consumer, consumer tells what to do if present
        // perform side effects
        token.ifPresent(System.out::print);

        // ifPresentOrElse(Consumer actionIfPresent,Runnable actionIfEmpty)
        token.ifPresentOrElse(t->System.out.println(t+" token found!"), ()->System.out.println("Token not found !"));
    }

    private static Optional<String> findUserFromCache(int id) {
        Map<Integer,String> usersMap = Map.of(1,"Alice",2,"Bob",3,"Charlie");
        return Optional.ofNullable(usersMap.get(id));
    }
}
