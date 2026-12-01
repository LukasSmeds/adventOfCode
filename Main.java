import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Whoopsie! I forgot to use gradle arguments for year and day:");
            System.out.println("Usage: ./gradlew run -q --args=\"<year> <day>\"");
            System.out.println("Example: ./gradlew run -q --args=\"26 1\"");
            return;
        }

        String year = args[0];
        String day = args[1];
        String className = "years.y" + year + ".Day" + day;

        try {
            Class<?> dayClass = Class.forName(className);   // Here I search for the class given the arguments
            Method runMethod = dayClass.getMethod("run");   // Here I get the run method for that class
            runMethod.invoke(null);                         // And lastly, here I run that method, using null since run() is static
        } catch (ClassNotFoundException e) {
            // This is if I pass argument where I haven't created the class yet.
            System.err.println("Could not find solution class: " + className);
        } catch (NoSuchMethodException e) {
            // And this is if I don't have a (static) run() method.
            System.err.println(className + " must have a 'public static void run()' method.");
        }
    }
}
