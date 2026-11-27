
package minicomputer1;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        if (name == null || name.trim().isEmpty()
                || cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("Invalid computer configuration");
        }

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void powerOn() {
        if (poweredOn) {
            System.out.println("Computer is already ON.");
        } else {
            poweredOn = true;
            System.out.println("Computer powered ON.");
        }
    }

    public void shutdown() {
        if (!poweredOn) {
            System.out.println("Computer is already OFF.");
        } else {
            poweredOn = false;
            cpu.resetRegisters();
            ram.release(ram.getUsedMemory());
            System.out.println("Computer powered OFF.");
        }
    }

    public void displayPowerStatus() {
        System.out.println("Power Status: "
                + (poweredOn ? "ON" : "OFF"));
    }

    public void displaySpecifications() {
        System.out.println("===== Computer Specifications =====");
        System.out.println("Computer Name: " + name);

        displayPowerStatus();

        System.out.println("\n--- CPU ---");
        cpu.displaySpecifications();

        System.out.println("\n--- RAM ---");
        ram.displayMemory();

        System.out.println("\n--- Storage ---");
        storage.displaySpecifications();
    }
}
