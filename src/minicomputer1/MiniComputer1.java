
package minicomputer1;

import java.util.Scanner;

public class MiniComputer1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CPU cpu = new CPU("Intel Core i5", 4, 3.2);
        RAM ram = new RAM(8192);
        Storage storage = new Storage("Hard Disk", 512);

        Computer computer = new Computer(
                "MiniComputer", cpu, ram, storage);

        int choice = -1;

        do {

            System.out.println("\n===== MiniComputer System =====");
            System.out.println("1. Power ON");
            System.out.println("2. Shut Down");
            System.out.println("3. Display Specifications");
            System.out.println("4. Display Power Status");
            System.out.println("5. Display RAM");
            System.out.println("6. Allocate RAM");
            System.out.println("7. Release RAM");
            System.out.println("8. Display Storage");
            System.out.println("9. Store Data");
            System.out.println("10. Remove Data");
            System.out.println("11. Create New Computer");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        computer.powerOn();
                        break;

                    case 2:
                        computer.shutdown();
                        break;

                    case 3:
                        computer.displaySpecifications();
                        break;

                    case 4:
                        computer.displayPowerStatus();
                        break;

                    case 5:
                        computer.getRAM().displayMemory();
                        break;

                    case 6:
                        System.out.print("Enter amount in MB: ");
                        int allocate = Integer.parseInt(input.nextLine());

                        if (computer.getRAM().allocate(allocate)) {
                            System.out.println("Memory allocated successfully.");
                        } else {
                            System.out.println("Invalid allocation.");
                        }
                        break;

                    case 7:
                        System.out.print("Enter amount in MB: ");
                        int release = Integer.parseInt(input.nextLine());

                        if (computer.getRAM().release(release)) {
                            System.out.println("Memory released successfully.");
                        } else {
                            System.out.println("Invalid release.");
                        }
                        break;

                    case 8:
                        computer.getStorage().displaySpecifications();
                        break;

                    case 9:
                        System.out.print("Enter amount in GB: ");
                        int store = Integer.parseInt(input.nextLine());

                        if (computer.getStorage().storeData(store)) {
                            System.out.println("Data stored successfully.");
                        } else {
                            System.out.println("Invalid storage operation.");
                        }
                        break;

                    case 10:
                        System.out.print("Enter amount in GB: ");
                        int remove = Integer.parseInt(input.nextLine());

                        if (computer.getStorage().removeData(remove)) {
                            System.out.println("Data removed successfully.");
                        } else {
                            System.out.println("Invalid removal.");
                        }
                        break;

                    case 11:
                        System.out.print("Computer name: ");
                        String name = input.nextLine();

                        System.out.print("CPU model: ");
                        String model = input.nextLine();

                        System.out.print("Number of cores: ");
                        int cores = Integer.parseInt(input.nextLine());

                        System.out.print("Clock speed in GHz: ");
                        double speed = Double.parseDouble(input.nextLine());

                        System.out.print("RAM capacity in MB: ");
                        int ramCapacity = Integer.parseInt(input.nextLine());

                        System.out.print("Storage name: ");
                        String storageName = input.nextLine();

                        System.out.print("Storage capacity in GB: ");
                        int storageCapacity = Integer.parseInt(input.nextLine());

                        computer = new Computer(
                                name,
                                new CPU(model, cores, speed),
                                new RAM(ramCapacity),
                                new Storage(storageName, storageCapacity)
                        );

                        System.out.println("Computer created successfully.");
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }

        } while (choice != 0);

        input.close();
    }
}
