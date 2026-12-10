package minicomputer1;

public class SSD extends Storage {
    public SSD(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public boolean readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return false;
        }
        System.out.println("SSD read: " + amount * 2000L + " simulated ms.");
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (!storeData(amount)) {
            return false;
        }
        System.out.println("SSD write: " + amount * 2500L + " simulated ms.");
        return true;
    }
}
