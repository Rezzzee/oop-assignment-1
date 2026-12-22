import java.util.Scanner;

public class Main {

    private static LockerRoom createDefaultRoom() {
        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        return room;
    }

    private static void runTask4(String barcode) {
        if (barcode == null || !barcode.matches("\\d{6}")) {
            System.out.println("Error: barcode must contain 6 digits");
            return;
        }

        LockerRoom room = createDefaultRoom();

        // S1-S6 put their bags in barcode order.
        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            int bagSize = (digit + 1) * 5;

            Student student = new Student("S" + (i + 1), bagSize);
            Locker locker = room.put(student);

            if (locker == null) {
                System.out.println("Error: no free locker for " + student.getName());
            } else {
                System.out.println(student.getName() + " -> locker " + locker.getNumber());
            }
        }

        // S2 and S5 take their bags.
        room.take("S2");
        room.take("S5");
        // i want to sleeeeep
        // S7 and S8 arrive afterward.
        Student s7 = new Student("S7", 40);
        Student s8 = new Student("S8", 15);

        Locker locker7 = room.put(s7);
        if (locker7 == null) {
            System.out.println("Error: no free locker for S7");
        }

        Locker locker8 = room.put(s8);
        if (locker8 == null) {
            System.out.println("Error: no free locker for S8");
        }

        System.out.println();
        System.out.println(room.getReport());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = createDefaultRoom();

        System.out.println("Initial lockers:");
        System.out.println(room.getStatus());

        System.out.println("Commands:");
        System.out.println("put name size");
        System.out.println("take name");
        System.out.println("where name");
        System.out.println("status");
        System.out.println("report");
        System.out.println("task4 barcode");
        System.out.println("exit");

        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");

            try {
                switch (words[0].toLowerCase()) {
                    case "put": {
                        if (words.length != 3) {
                            System.out.println("Error: use put name size");
                            break;
                        }

                        String name = words[1];
                        int size = Integer.parseInt(words[2]);

                        if (room.findLocker(name) != null) {
                            System.out.println("Error: " + name + " already has a locker");
                            break;
                        }

                        Student student = new Student(name, size);
                        Locker locker = room.put(student);

                        if (locker == null) {
                            System.out.println("Error: no free locker for " + name);
                        } else {
                            System.out.println(name + " -> locker "
                                    + locker.getNumber() + " (" + locker.getSize() + " l)");
                        }
                        break;
                    }

                    case "take": {
                        if (words.length != 2) {
                            System.out.println("Error: use take name");
                            break;
                        }

                        String name = words[1];
                        Locker locker = room.take(name);

                        if (locker == null) {
                            System.out.println("Error: " + name + " has no locker");
                        } else {
                            System.out.println(name + " took the bag from locker "
                                    + locker.getNumber());
                        }
                        break;
                    }

                    case "where": {
                        if (words.length != 2) {
                            System.out.println("Error: use where name");
                            break;
                        }

                        Locker locker = room.findLocker(words[1]);

                        if (locker == null) {
                            System.out.println("Error: " + words[1] + " has no locker");
                        } else {
                            System.out.println(words[1] + ": locker " + locker.getNumber());
                        }
                        break;
                    }

                    case "status":
                        System.out.print(room.getStatus());
                        break;

                    case "report":
                        System.out.println(room.getReport());
                        break;

                    case "task4":
                        if (words.length != 2) {
                            System.out.println("Error: use task4 barcode");
                        } else {
                            runTask4(words[1]);
                        }
                        break;

                    case "exit":
                        System.out.println("Program finished.");
                        scanner.close();
                        return;
                        //no way no way

                    default:
                        System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: size must be an integer");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
