public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("Locker room is full");
        }

        // Locker numbers follow the order in which lockers are added.
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findLocker(String name) {
        if (name == null) {
            return null;
        }

        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();

            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }

        return null;
    }

    public Locker put(Student student) {
        if (student == null) {
            return null;
        }

        // A student may have only one locker at a time.
        if (findLocker(student.getName()) != null) {
            return null;
        }

        Locker bestLocker = null;

        // Find the smallest suitable free locker.
        // If sizes are equal, choose the lower locker number.
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];

            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (bestLocker == null
                        || current.getSize() < bestLocker.getSize()
                        || (current.getSize() == bestLocker.getSize()
                        && current.getNumber() < bestLocker.getNumber())) {
                    bestLocker = current;
                }
            }
        }

        if (bestLocker != null && bestLocker.put(student)) {
            return bestLocker;
        }

        return null;
    }

    public Locker take(String name) {
        Locker locker = findLocker(name);

        if (locker == null) {
            return null;
        }

        locker.take();
        return locker;
    }

    public int getCount() {
        return count;
    }

    public String getStatus() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result.append("Locker ")
                    .append(locker.getNumber())
                    .append(" (")
                    .append(locker.getSize())
                    .append(" l): ");

            if (locker.isFree()) {
                result.append("free");
            } else {
                Student owner = locker.getOwner();
                result.append(owner.getName())
                        .append(", bag ")
                        .append(owner.getBagSize())
                        .append(" l");
            }

            result.append(System.lineSeparator());
        }

        return result.toString();
    }

    public String getReport() {
        StringBuilder result = new StringBuilder();

        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyOccupiedVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result.append("Locker ")
                    .append(locker.getNumber())
                    .append(" (")
                    .append(locker.getSize())
                    .append(" l): ");

            if (locker.isFree()) {
                result.append("free");
                freeVolume += locker.getSize();
            } else {
                Student owner = locker.getOwner();
                int empty = locker.getEmptySpace();

                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagsVolume += owner.getBagSize();
                emptyOccupiedVolume += empty;

                result.append(owner.getName())
                        .append(", bag ")
                        .append(owner.getBagSize())
                        .append(" l, empty ")
                        .append(empty)
                        .append(" l");
            }

            result.append(System.lineSeparator());
        }

        result.append("Occupied lockers: ")
                .append(occupiedCount)
                .append(" of ")
                .append(count)
                .append(System.lineSeparator());

        result.append("Free volume: ")
                .append(freeVolume)
                .append(" l")
                .append(System.lineSeparator());

        result.append("Occupied volume: ")
                .append(occupiedVolume)
                .append(" l (bags ")
                .append(bagsVolume)
                .append(" l, empty ")
                .append(emptyOccupiedVolume)
                .append(" l)");

        return result.toString();
    }
}
