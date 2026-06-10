import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Consumer<String[]>> commandsRegistry = new HashMap<>();
        boolean isRunning = true;

        commandsRegistry.put("hello", (params) -> System.out.println("Hello"));

        try {
            while (true) {

            }
            System.in.read();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}