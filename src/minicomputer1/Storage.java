package minicomputer1;

public abstract class Storage {

    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {
        if (deviceName == null || deviceName.trim().isEmpty()
                || totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid storage specifications");
        }

        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(int amount) {
        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }

        usedCapacity += amount;
        return true;
    }

    public boolean removeData(int amount) {
        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }

        usedCapacity -= amount;
        return true;
    }

    public abstract boolean readData(int amount);
    public abstract boolean writeData(int amount);

    public void displaySpecifications() {
        System.out.println("Storage Name: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Capacity: "
                + getAvailableCapacity() + " GB");
    }
}
