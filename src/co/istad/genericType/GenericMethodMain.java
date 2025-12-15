package co.istad.genericType;

public class GenericMethodMain {
    public static void main(String[] args) {
        GenericMethodDemo data = new GenericMethodDemo();

        data.print("string", 3);
        data.print(123, 22.2);
        data.print(true, "a");
        data.print(12.6, "floatNumber");
    }
}
