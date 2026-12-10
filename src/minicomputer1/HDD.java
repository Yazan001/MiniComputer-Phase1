package minicomputer1;

public class HDD extends Storage {
    public HDD(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public boolean readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return false;
        }
        System.out.println("HDD read: " + amount * 8000L + " simulated ms.");
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (!storeData(amount)) {
            return false;
        }
        System.out.println("HDD write: " + amount * 10000L + " simulated ms.");
        return true;
    }
}
