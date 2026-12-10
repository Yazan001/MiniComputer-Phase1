package minicomputer1;

public class Keyboard implements Connectable {
    @Override
    public String getName() {
        return "Keyboard";
    }

    @Override
    public void connect() {
        System.out.println("Keyboard connected: ready for input.");
    }

    @Override
    public void disconnect() {
        System.out.println("Keyboard disconnected: input stopped.");
    }
}
