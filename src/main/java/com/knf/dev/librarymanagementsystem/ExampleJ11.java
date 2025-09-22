import java.util.ArrayList; 
import java.util.List; 
import java.util.concurrent.Callable; 
import java.util.concurrent.ExecutionException; 
import java.util.concurrent.ExecutorService; 
import java.util.concurrent.Executors; 
import java.util.concurrent.Future;

public class ExampleJ11 {
    public String dayName(int day) {
        switch (day) {
            case 1:
                return "Lundi";
            case 2:
                return "Mardi";
            case 3:
                return "Mercredi";
            case 4:
                return "Jeudi";
            case 5:
                return "Vendredi";
            case 6:
                return "Samedi";
            case 7:
                return "Dimanche";
            default:
                throw new IllegalArgumentException("Jour invalide: " + day);
        }
    }

    public String describe(Object o) {
        if (o instanceof String) {
            String s = (String) o; // cast manuel requis en Java 11
            return "String: " + s.toUpperCase();
        } else if (o instanceof Number) {
            Number n = (Number) o;
            return "Number: " + n.intValue();
        } else {
            return "Unknown";
        }
    }

    public String jsonFor(String name, int age) {
        // Pas de text blocks en Java 11
        return "{\n" +
            "  \"name\": \"" + name + "\",\n" +
            "  \"age\": " + age + "\n" +
            "}";
    }

    public String headTail(List<String> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Liste vide");
        }
        String first = list.get(0); // Pas de getFirst/getLast en Java 11
        String last = list.get(list.size() - 1);
        return "first=" + first + ", last=" + last;
    }

    public int computeAsyncSum(List<Integer> inputs) throws InterruptedException, ExecutionException {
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

    public static void main(String[] args) throws Exception {
        ExampleJ11 ex = new ExampleJ11();
        System.out.println(ex.dayName(1));
        System.out.println(ex.describe("hello"));
        System.out.println(ex.jsonFor("Alice", 30));
        System.out.println(ex.headTail(List.of("a", "b", "c")));
        System.out.println(ex.computeAsyncSum(List.of(1, 2, 3, 4)));
    }
}