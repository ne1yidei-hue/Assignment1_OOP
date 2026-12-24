import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = readLockerRoom(scanner);
        if (room == null) {
            return;
        }

        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) {
                break;
            }
            handleCommand(room, line);
        }
    }

    private static LockerRoom readLockerRoom(Scanner scanner) {
        int capacity = readCapacity(scanner);
        if (capacity < 0) {
            return null;
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) {
                return null;
            }
            String[] tokens = line.split("\\s+");
            if (tokens.length != capacity) {
                System.out.println("Error: expected " + capacity + " locker sizes");
                continue;
            }
            try {
                LockerRoom candidate = new LockerRoom(capacity);
                for (String token : tokens) {
                    int size = parseInt(token, "a locker size must be an integer");
                    candidate.addLocker(size);
                }
                return candidate;
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return null;
    }

    private static int readCapacity(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) {
                return -1;
            }
            try {
                int capacity = parseInt(line, "locker count must be an integer");
                new LockerRoom(capacity);
                return capacity;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return -1;
    }

    private static void handleCommand(LockerRoom room, String line) {
        String[] words = line.split("\\s+");
        String command = words[0].toLowerCase();

        try {
            switch (command) {
                case "put":
                    if (words.length != 3) {
                        System.out.println("Error: usage: put <name> <size>");
                        return;
                    }
                    int bagSize = parseInt(words[2], "a bag size must be an integer");
                    Student student = new Student(words[1], bagSize);
                    Locker assigned = room.put(student);
                    System.out.println(student.getName() + " -> locker " + assigned.getNumber()
                            + " (" + assigned.getSize() + " l)");
                    break;

                case "take":
                    if (words.length != 2) {
                        System.out.println("Error: usage: take <name>");
                        return;
                    }
                    Locker freed = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + freed.getNumber());
                    break;

                case "where":
                    if (words.length != 2) {
                        System.out.println("Error: usage: where <name>");
                        return;
                    }
                    Locker found = room.where(words[1]);
                    System.out.println(words[1] + ": locker " + found.getNumber());
                    break;

                case "status":
                    if (words.length != 1) {
                        System.out.println("Error: usage: status");
                        return;
                    }
                    System.out.println(room.getStatus());
                    break;

                case "report":
                    if (words.length != 1) {
                        System.out.println("Error: usage: report");
                        return;
                    }
                    System.out.println(room.getReport());
                    break;

                default:
                    System.out.println("Error: unknown command '" + words[0] + "'");
                    break;
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static int parseInt(String value, String errorMessage) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
