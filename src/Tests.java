import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Tests {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.printf("%-3s | %-34s | %-47s | %-47s | %-6s%n",
                "#", "Input", "Expected", "Actual", "Result");
        System.out.println("----+------------------------------------+-------------------------------------------------+-------------------------------------------------+-------");

        testPutNormal();
        testExactFitAndTieBreak();
        testBoundaryMinMaxBag();
        testReuseFreedLocker();
        testNoFreeLocker();
        testDuplicateStudent();
        testInvalidBagSizeHigh();
        testInvalidBagSizeZero();
        testInvalidLockerSize();
        testTakeNonExistentStudent();
        testWhereFoundAndMissing();
        testNonIntegerBagSize();
        testUnknownCommand();
        testReportTotals();
        testTask4Barcode260710();

        System.out.println("----+------------------------------------+-------------------------------------------------+-------------------------------------------------+-------");
        System.out.println("Total: " + (passed + failed) + " tests, " + passed + " PASS, " + failed + " FAIL");
    }

    private static LockerRoom createDefaultRoom() {
        int[] sizes = {10, 20, 20, 30, 50, 80};
        LockerRoom room = new LockerRoom(sizes.length);
        for (int s : sizes) {
            room.addLocker(s);
        }
        return room;
    }

    private static void check(int id, String input, String expected, String actual) {
        boolean ok = expected.equals(actual);
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.printf("%-3d | %-34s | %-47s | %-47s | %-6s%n",
                id, input, expected, actual, ok ? "PASS" : "FAIL");
    }

    private static void testPutNormal() {
        LockerRoom room = createDefaultRoom();
        Locker l = room.put(new Student("Aliya", 15));
        String actual = "Aliya -> locker " + l.getNumber() + " (" + l.getSize() + " l)";
        check(1, "put Aliya 15 (normal)", "Aliya -> locker 2 (20 l)", actual);
    }

    private static void testExactFitAndTieBreak() {
        LockerRoom room = createDefaultRoom();
        Locker l1 = room.put(new Student("Aliya", 20));
        Locker l2 = room.put(new Student("Dias", 20));
        String actual = "l" + l1.getNumber() + "(" + l1.getSize() + "), l"
                + l2.getNumber() + "(" + l2.getSize() + ")";
        check(2, "put Aliya 20; put Dias 20 (edge)", "l2(20), l3(20)", actual);
    }

    private static void testBoundaryMinMaxBag() {
        LockerRoom room = new LockerRoom(2);
        room.addLocker(1);
        room.addLocker(100);
        Locker l1 = room.put(new Student("Min", 1));
        Locker l2 = room.put(new Student("Max", 100));
        String actual = "l" + l1.getNumber() + "(" + l1.getSize() + "), l"
                + l2.getNumber() + "(" + l2.getSize() + ")";
        check(3, "bag 1->1 l; 100->100 l (edge)", "l1(1), l2(100)", actual);
    }

    private static void testReuseFreedLocker() {
        LockerRoom room = createDefaultRoom();
        room.put(new Student("Aliya", 15));
        room.take("Aliya");
        Locker reused = room.put(new Student("Nurlan", 18));
        String actual = "Nurlan -> locker " + reused.getNumber() + " (" + reused.getSize() + " l)";
        check(4, "put/take Aliya; Nurlan 18 (edge)", "Nurlan -> locker 2 (20 l)", actual);
    }

    private static void testNoFreeLocker() {
        LockerRoom room = createDefaultRoom();
        String actual;
        try {
            room.put(new Student("Timur", 90));
            actual = "assigned";
        } catch (IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        }
        check(5, "put Timur 90 (edge: too big)", "Error: no free locker for Timur", actual);
    }

    private static void testDuplicateStudent() {
        LockerRoom room = createDefaultRoom();
        room.put(new Student("Aliya", 15));
        String actual;
        try {
            room.put(new Student("Aliya", 5));
            actual = "assigned";
        } catch (IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        }
        check(6, "put Aliya 5 twice (invalid)", "Error: Aliya already has a locker", actual);
    }

    private static void testInvalidBagSizeHigh() {
        String actual;
        try {
            new Student("Erlan", 120);
            actual = "created";
        } catch (IllegalArgumentException e) {
            actual = "Error: " + e.getMessage();
        }
        check(7, "put Erlan 120 (invalid)", "Error: a bag must have 1-100 l", actual);
    }

    private static void testInvalidBagSizeZero() {
        String actual;
        try {
            new Student("Aruzhan", 0);
            actual = "created";
        } catch (IllegalArgumentException e) {
            actual = "Error: " + e.getMessage();
        }
        check(8, "put Aruzhan 0 (invalid)", "Error: a bag must have 1-100 l", actual);
    }

    private static void testInvalidLockerSize() {
        String actual;
        try {
            LockerRoom room = new LockerRoom(3);
            room.addLocker(10);
            room.addLocker(0);
            actual = "added";
        } catch (IllegalArgumentException e) {
            actual = "Error: " + e.getMessage();
        }
        check(9, "lockers: 10 0 30 (invalid)", "Error: a locker size must be 1-100", actual);
    }

    private static void testTakeNonExistentStudent() {
        LockerRoom room = createDefaultRoom();
        String actual;
        try {
            room.take("Bob");
            actual = "taken";
        } catch (IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        }
        check(10, "take Bob (invalid)", "Error: Bob has no locker", actual);
    }

    private static void testWhereFoundAndMissing() {
        LockerRoom room = createDefaultRoom();
        room.put(new Student("Dias", 25));
        String found = "Dias: locker " + room.where("Dias").getNumber();
        String missing;
        try {
            room.where("Bob");
            missing = "found";
        } catch (IllegalStateException e) {
            missing = "Error: " + e.getMessage();
        }
        check(11, "where Dias; where Bob (normal/inv)",
                "Dias: locker 4; Error: Bob has no locker", found + "; " + missing);
    }

    private static void testNonIntegerBagSize() {
        String out = runMain("2\n10 20\nput Aliya abc\nexit\n");
        String[] lines = out.trim().split("\\R");
        check(12, "put Aliya abc (invalid)",
                "Error: a bag size must be an integer", lines[2]);
    }

    private static void testUnknownCommand() {
        String out = runMain("2\n10 20\nfoo\nexit\n");
        String[] lines = out.trim().split("\\R");
        check(13, "foo (invalid command)",
                "Error: unknown command 'foo'", lines[2]);
    }

    private static void testReportTotals() {
        LockerRoom room = createDefaultRoom();
        room.put(new Student("Aliya", 15));
        room.put(new Student("Dias", 25));
        room.put(new Student("Erlan", 18));
        String[] lines = room.getReport().split("\\R");
        String actual = lines[lines.length - 1];
        check(14, "Task 3 report last line (normal)",
                "Occupied volume: 70 l (bags 58 l, empty 12 l)", actual);
    }

    private static void testTask4Barcode260710() {
        LockerRoom room = createDefaultRoom();
        room.put(new Student("S1", 15));
        room.put(new Student("S2", 35));
        room.put(new Student("S3", 5));
        room.put(new Student("S4", 40));
        room.put(new Student("S5", 10));
        room.put(new Student("S6", 5));
        room.take("S2");
        room.take("S5");
        room.put(new Student("S7", 40));
        room.put(new Student("S8", 15));
        String[] lines = room.getReport().split("\\R");
        String actual = lines[lines.length - 1];
        check(15, "Task 4 barcode 260710 report",
                "Occupied volume: 210 l (bags 120 l, empty 90 l)", actual);
    }

    private static String runMain(String input) {
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
            System.setIn(originalIn);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
