public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("locker room capacity must be positive");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (findLocker(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker candidate = lockers[i];
            if (!candidate.isFree()) {
                continue;
            }
            if (candidate.getSize() < student.getBagSize()) {
                continue;
            }
            if (best == null
                    || candidate.getSize() < best.getSize()
                    || (candidate.getSize() == best.getSize() && candidate.getNumber() < best.getNumber())) {
                best = candidate;
            }
        }

        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }

        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    public Locker where(String name) {
        String cleanName = validateName(name);
        Locker locker = findLocker(cleanName);
        if (locker == null) {
            throw new IllegalStateException(cleanName + " has no locker");
        }
        return locker;
    }

    public Locker findLocker(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        String cleanName = name.trim();
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(cleanName)) {
                return locker;
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return lockers.length;
    }

    public int getOccupiedCount() {
        int occupied = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                occupied++;
            }
        }
        return occupied;
    }

    public int getFreeVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                volume += lockers[i].getSize();
            }
        }
        return volume;
    }

    public int getOccupiedVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                volume += lockers[i].getSize();
            }
        }
        return volume;
    }

    public int getBagsVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                volume += lockers[i].getOwner().getBagSize();
            }
        }
        return volume;
    }

    public int getEmptyVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                volume += lockers[i].getEmptySpace();
            }
        }
        return volume;
    }

    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(System.lineSeparator());
            }
            sb.append(lockers[i].getStatusLine());
        }
        return sb.toString();
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(System.lineSeparator());
            }
            sb.append(lockers[i].getReportLine());
        }
        if (count > 0) {
            sb.append(System.lineSeparator());
        }
        sb.append("Occupied lockers: ").append(getOccupiedCount()).append(" of ").append(count)
                .append(System.lineSeparator())
                .append("Free volume: ").append(getFreeVolume()).append(" l")
                .append(System.lineSeparator())
                .append("Occupied volume: ").append(getOccupiedVolume())
                .append(" l (bags ").append(getBagsVolume())
                .append(" l, empty ").append(getEmptyVolume()).append(" l)");
        return sb.toString();
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("student name cannot be empty");
        }
        return name.trim();
    }
}
