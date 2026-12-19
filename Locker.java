public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Invalid locker");
        }
        this.number = number;
        this.size = size;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null || !isFree()) {
            System.out.println("Error: cannot put bag");
        } else if (student.getBagSize() > size) {
            System.out.println("Error: bag is too big");
        } else {
            owner = student;
        }
    }

    public void take() {
        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}