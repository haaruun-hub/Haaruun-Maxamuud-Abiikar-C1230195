package Assignment;

public class Main {
    public static void main(String[] args) {
        Array h=new Array<>(2);
        h.add(100);
        h.add(100);
        h.add(100);
        h.add(100);
        h.printStack();
        h.remove();
    }
}
