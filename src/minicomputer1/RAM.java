
package minicomputer1;

public class RAM {

    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {
        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid RAM capacity");
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocate(int amount) {
        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }

        usedMemory += amount;
        return true;
    }

    public boolean release(int amount) {
        if (amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }

    public void displayMemory() {
        System.out.println("Total RAM: " + totalCapacity + " MB");
        System.out.println("Used RAM: " + usedMemory + " MB");
        System.out.println("Available RAM: " 
                + getAvailableMemory() + " MB");
    }
}
