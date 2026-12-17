package reversi;

public class App {

    public static String greet(String name) {
        if (name == null || name.isEmpty()) {
            return "Hello stranger!";
        }
        return "Hello " + name + "!";
    }

    public static void main(String[] args) {
        String name;
        if (args.length > 0) {
            name = args[0];
        } else {
            name = "";
        }
        System.out.println(greet(name));
    }
}