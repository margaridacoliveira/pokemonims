package moves;

// abstract class that defines the attributes and methods shared by all moves
public abstract class Move {

    private final String name;
    private final int maxPP;
    private int currentPP;

    // constructor for moves with limited pp
    public Move(String name, int maxPP) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Move name cannot be empty");
        }
        if (maxPP <= 0) {
            throw new IllegalArgumentException("Maximum PP must be positive");
        }

        this.name = name;
        this.maxPP = maxPP;
        this.currentPP = maxPP;
    }

    // constructor for moves with unlimited pp, such as the fallback attack
    protected Move(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Move name cannot be empty");
        }

        this.name = name;
        this.maxPP = -1;
        this.currentPP = -1;
    }

    public String getName() {
        return name;
    }

    // returns -1 when the move has unlimited pp
    public int getMaxPP() {
        return maxPP;
    }

    // returns -1 when the move has unlimited pp
    public int getCurrentPP() {
        return currentPP;
    }

    public boolean hasPP() {
        return maxPP == -1 || currentPP > 0;
    }

    // unlimited pp moves are never decremented
    protected boolean usePP() {
        if (maxPP == -1) {
            return true;
        }

        if (currentPP > 0) {
            currentPP--;
            return true;
        }

        return false;
    }

    // restore only moves with limited pp
    public void restorePP() {
        if (maxPP != -1) {
            currentPP = maxPP;
        }
    }

    // each subclass defines its own effect
    public abstract String apply(Creature user, Creature target);
}
