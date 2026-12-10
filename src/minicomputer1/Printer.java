package minicomputer1;

public class Printer implements Connectable {
    @Override
    public String getName() {
        return "Printer";
    }

    @Override
    public void connect() {
        System.out.println("Printer connected: ready to print.");
    }

    @Override
    public void disconnect() {
        System.out.println("Printer disconnected: printing stopped.");
    }
}
