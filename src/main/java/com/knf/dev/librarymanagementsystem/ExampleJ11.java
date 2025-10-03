import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExampleJ11 {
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

    public String jsonFor(String name, int age) {
        return """
            {
              "name": "%s",
              "age": %d
            }
            """.formatted(name, age);
    }

    public String headTail(List<String> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Liste vide");
        }
        String first = list.get(0);
        String last = list.get(list.size() - 1);
        return "first=%s, last=%s".formatted(first, last);
    }

    public int computeAsyncSum(List<Integer> inputs) throws InterruptedException, ExecutionException {
        if (inputs == null || inputs.isEmpty()) {
            return 0;
        }
        ExecutorService pool = Executors.newFixedThreadPool(Math.min(inputs.size(), Runtime.getRuntime().availableProcessors()));
        try {
            List<Callable<Integer>> tasks = inputs.stream().<Callable<Integer>>map(v -> () -> v).toList();
            List<Future<Integer>> futures = pool.invokeAll(tasks);
            return futures.stream().mapToInt(f -> {
                try {
                    return f.get();
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }).sum();
        } finally {
            pool.shutdown();
        }
    }

    public static void main(String[] args) throws Exception {
        ExampleJ11 ex = new ExampleJ11();
        System.out.println(ex.dayName(1));
        System.out.println(ex.describe("hello"));
        System.out.println(ex.jsonFor("Alice", 30));
        System.out.println(ex.headTail(List.of("a", "b", "c")));
        System.out.println(ex.computeAsyncSum(List.of(1, 2, 3, 4)));
    }
}