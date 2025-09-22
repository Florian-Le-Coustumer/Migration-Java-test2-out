import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExampleJ11 {

    public static void main(String[] args) {
        
        int number; // Example variable for storing an integer
        String message; // Example variable for storing a string
        double result; // Example variable for storing a double value

        System.out.println("Welcome to ExampleJ11!");

        number = 10; // Assign a value to the integer variable
        result = number * 2.5; // Perform a calculation

        System.out.println("The result is: " + result);

        if (result > 20) {
            System.out.println("Result is greater than 20.");
        } else {
            System.out.println("Result is 20 or less.");
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("Loop iteration: " + i);
        }

        try {
            int parsedNumber = Integer.parseInt("123");
            System.out.println("Parsed number: " + parsedNumber);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        }
    }

    public Integer computeAsyncSum(List<Integer> inputs) throws InterruptedException, ExecutionException {
        if (inputs == null || inputs.isEmpty()) {
            return 0;
        }

        ExecutorService pool = Executors.newFixedThreadPool(Math.min(inputs.size(), Runtime.getRuntime().availableProcessors()));
        
        try {
            List<Callable<Integer>> tasks = new ArrayList<>();
            
            for (Integer v : inputs) {
                tasks.add(() -> v);
            }
            
            List<Future<Integer>> futures = pool.invokeAll(tasks);
            int sum = 0;
            
            for (Future<Integer> f : futures) {
                sum += f.get();
            }
            
            return sum;
        } finally {
            pool.shutdown();
        }
    }

    public String dayName(int day) {
        return switch (day) {
            case 1 -> "Lundi";
            case 2 -> "Mardi";
            case 3 -> "Mercredi";
            case 4 -> "Jeudi";
            case 5 -> "Vendredi";
            case 6 -> "Samedi";
            case 7 -> "Dimanche";
            default -> throw new IllegalArgumentException("Jour invalide: " + day);
        };
    }

    public String describe(Object o) {
        if (o instanceof String s) {
            return "String: " + s.toUpperCase();
        } else if (o instanceof Number n) {
            return "Number: " + n.intValue();
        } else {
            return "Unknown";
        }
    }

    public String headTail(List<String> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Liste vide");
        }
        
        String first = list.get(0);
        String last = list.get(list.size() - 1);
        
        return "first=" + first + ", last=" + last;
    }

    public String jsonFor(String name, int age) {
        String jsonString = "{\n";
        jsonString += "  \"name\": \"" + name + "\",\n";
        jsonString += "  \"age\": " + age + "\n";
        jsonString += "}";
        return jsonString;
    }

    public static void main(String[] args) throws Exception {
        ExampleJ11 ex = new ExampleJ11();
        
        System.out.println(ex.dayName(1));
        System.out.println(ex.describe("hello"));
        System.out.println(ex.jsonFor("Alice", 30));
        System.out.println(ex.headTail(List.of("a", "b", "c")));
        System.out.println(ex.computeAsyncSum(List.of(1, 2, 3, 4)).get());
    }
}