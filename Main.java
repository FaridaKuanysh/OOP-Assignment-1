public class Main {

    public static LockerRoom createRoom() {
        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        return room;
    }

    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1");

        LockerRoom room1 = createRoom();
        room1.status();

        LockerRoom wrong = new LockerRoom(3);
        wrong.addLocker(0);

        // Task 2
        System.out.println("\nTask 2");

        LockerRoom room2 = createRoom();

        room2.put(new Student("Aliya", 15));
        room2.put(new Student("Dias", 25));
        room2.put(new Student("Timur", 90));
        room2.put(new Student("Aliya", 5));

        try {
            room2.put(new Student("Erlan", 120));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        room2.take("Aliya");
        room2.take("Bob");
        room2.status();

        // Task 3
        System.out.println("\nTask 3");

        LockerRoom room3 = createRoom();

        room3.put(new Student("Aliya", 15));
        room3.put(new Student("Dias", 25));
        room3.put(new Student("Erlan", 18));

        room3.where("Dias");
        room3.where("Bob");
        room3.report();

        // Task 4
        System.out.println("\nTask 4");

        LockerRoom room4 = createRoom();

        room4.put(new Student("S1", 15));
        room4.put(new Student("S2", 35));
        room4.put(new Student("S3", 15));
        room4.put(new Student("S4", 30));
        room4.put(new Student("S5", 40));
        room4.put(new Student("S6", 10));

        room4.take("S2");
        room4.take("S5");

        room4.put(new Student("S7", 40));
        room4.put(new Student("S8", 15));

        room4.report();

        // Task 5
        System.out.println("\nTask 5");

        LockerRoom room5 = createRoom();

        System.out.println("Test 1");
        room5.put(new Student("Aliya", 15));

        System.out.println("Test 2");
        room5.put(new Student("Dias", 20));

        System.out.println("Test 3");
        room5.put(new Student("Aruzhan", 10));

        System.out.println("Test 4");
        room5.put(new Student("Timur", 90));

        System.out.println("Test 5");
        room5.put(new Student("Aliya", 5));

        System.out.println("Test 6");
        room5.take("Aliya");

        System.out.println("Test 7");
        room5.take("Bob");

        System.out.println("Test 8");
        try {
            room5.put(new Student("Erlan", 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Test 9");
        try {
            room5.put(new Student("Erlan", 120));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Test 10");
        room5.put(new Student("Sultan", 80));
    }
}