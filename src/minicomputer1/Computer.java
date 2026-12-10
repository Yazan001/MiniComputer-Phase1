package minicomputer1;

import java.util.ArrayList;

public class Computer {

    private final ArrayList<Connectable> devices = new ArrayList<>();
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

    private void checkReplacement(Object component) {
        if (poweredOn) {
            throw new IllegalStateException("Shut down before replacing internal hardware.");
        }
        if (component == null) {
            throw new IllegalArgumentException("Missing component.");
        }
    }

    public void replaceCPU(CPU replacement) {
        checkReplacement(replacement);
        cpu = replacement;
    }

    public void replaceRAM(RAM replacement) {
        checkReplacement(replacement);
        ram = replacement;
    }

    public void replaceStorage(Storage replacement) {
        checkReplacement(replacement);
        storage = replacement;
    }

    public void connectDevice(Connectable device) {
        if (device == null) {
            throw new IllegalArgumentException("Missing device.");
        }
        for (Connectable current : devices) {
            if (current.getName().equals(device.getName())) {
                throw new IllegalArgumentException("Device already connected.");
            }
        }
        devices.add(device);
        device.connect();
    }

    public void displayDevices() {
        if (devices.isEmpty()) {
            System.out.println("No connected devices.");
        }
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". " + devices.get(i).getName());
        }
    }

    public void disconnectDevice(int number) {
        if (number < 1 || number > devices.size()) {
            throw new IllegalArgumentException("Unknown device number.");
        }
        devices.remove(number - 1).disconnect();
    }
}
