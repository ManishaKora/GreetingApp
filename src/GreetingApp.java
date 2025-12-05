public class GreetingApp {
    public static void main(String[] args) {
        System.out.println("Hello, welcome to GitHub learning project!");
        System.out.println("New update from feature branch!");
        greetUser("Manisha");
    }

    public static void greetUser(String name) {
        System.out.println("Hi " + name + ", you successfully ran your first GitHub project!");
    }
}