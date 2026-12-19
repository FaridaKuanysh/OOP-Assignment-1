public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Invalid capacity");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: invalid locker size");
            return;
        }

        if (count == lockers.length) {
            System.out.println("Error: room is full");
            return;
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            if (!l.isFree() && l.getOwner().getName().equals(name)) {
                return l;
            }
        }
        return null;
    }

    public void put(Student student) {
        if (student == null) {
            System.out.println("Error: invalid student");
            return;
        }

        if (findLocker(student.getName()) != null) {
            System.out.println("Error: " + student.getName()
                    + " already has a locker");
            return;
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            if (l.isFree() && l.getSize() >= student.getBagSize()) {
                if (best == null || l.getSize() < best.getSize()) {
                    best = l;
                }
            }
        }

        if (best == null) {
            System.out.println("Error: no free locker for "
                    + student.getName());
        } else {
            best.put(student);
            System.out.println(student.getName() + " -> locker "
                    + best.getNumber() + " (" + best.getSize() + " l)");
        }
    }

    public void take(String name) {
        Locker l = findLocker(name);

        if (l == null) {
            System.out.println("Error: " + name + " has no locker");
        } else {
            l.take();
            System.out.println(name + " took the bag from locker "
                    + l.getNumber());
        }
    }

    public void where(String name) {
        Locker l = findLocker(name);

        if (l == null) {
            System.out.println("Error: " + name + " has no locker");
        } else {
            System.out.println(name + ": locker " + l.getNumber());
        }
    }

    public void status() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            System.out.print("Locker " + l.getNumber()
                    + " (" + l.getSize() + " l): ");

            if (l.isFree()) {
                System.out.println("free");
            } else {
                System.out.println(l.getOwner().getName()
                        + ", bag " + l.getOwner().getBagSize() + " l");
            }
        }
    }

    public void report() {
        int occupied = 0;
        int free = 0;
        int volume = 0;
        int bags = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            System.out.print("Locker " + l.getNumber()
                    + " (" + l.getSize() + " l): ");

            if (l.isFree()) {
                free += l.getSize();
                System.out.println("free");
            } else {
                occupied++;
                volume += l.getSize();
                bags += l.getOwner().getBagSize();

                System.out.println(l.getOwner().getName()
                        + ", bag " + l.getOwner().getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l");
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + free + " l");
        System.out.println("Occupied volume: " + volume
                + " l (bags " + bags + " l, empty " + (volume - bags) + " l)");
    }
}