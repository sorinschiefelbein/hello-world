package edu.example.hello;

/** Prints a greeting. Pass a name as an argument to personalize it. */
public class HelloWorld {

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "james";
        System.out.println(greet(name));
    }

    static String greet(String name) {
        return "Hello, " + name + "!";
    }
}
