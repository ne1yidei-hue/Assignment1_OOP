public class Student {
    private static final int MIN_BAG_SIZE = 1;
    private static final int MAX_BAG_SIZE = 100;

    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("student name cannot be empty");
        }
        this.name = name.trim();
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int bagSize) {
        if (bagSize < MIN_BAG_SIZE || bagSize > MAX_BAG_SIZE) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        this.bagSize = bagSize;
    }

    @Override
    public String toString() {
        return name + ", bag " + bagSize + " l";
    }
}
