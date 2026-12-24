public class Locker {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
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
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("bag does not fit in locker " + number);
        }
        this.owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is already free");
        }
        Student previousOwner = owner;
        this.owner = null;
        return previousOwner;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public String getStatusLine() {
        String prefix = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return prefix + "free";
        }
        return prefix + owner.toString();
    }

    public String getReportLine() {
        if (isFree()) {
            return getStatusLine();
        }
        return getStatusLine() + ", empty " + getEmptySpace() + " l";
    }

    @Override
    public String toString() {
        return getStatusLine();
    }
}
