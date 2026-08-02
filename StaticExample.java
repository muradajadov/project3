public class StaticExample {

    static String company = "OpenAI";
    String name;

    public StaticExample(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println(name + " - " + company);
    }

    public static void main(String[] args) {

        StaticExample p1 = new StaticExample("Murad");
        StaticExample p2 = new StaticExample("Ali");

        p1.show();
        p2.show();
    }
}