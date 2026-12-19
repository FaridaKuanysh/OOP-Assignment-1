public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name;
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("Invalid bag size");
        }
        this.bagSize = bagSize;
    }
}