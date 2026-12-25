package moves;


// class move is abstract because we are not creating generic moves
// each type of move will define its own effect through its subclass
public abstract class Move {

    // attributes shared by all movements
    private String name;
    private int maxPP;
    private int currentPP;

    // when movement is created, constructor defines its name and maximum pp
    // when started, the pp is set at its max
    //max pp must be positive
    public Move(String name, int maxPP) {

        if (maxPP <= 0) {
            throw new IllegalArgumentException("Maximum PP must be positive");
        }

        this.name = name;
        this.maxPP = maxPP;
        this.currentPP = maxPP;
    }

    // getters to access the movement attributes
    public String getName() {
        return name;
    }

    public int getMaxPP() {
        return maxPP;
    }

    public int getCurrentPP() {
        return currentPP;
    }

    // check whether the move still has pp available
    public boolean hasPP() {
        return currentPP > 0;
    }

    // every time a move is used, one pp is spent
    // if there are no pp left, the move cannot be used
    protected boolean usePP() {
        if (currentPP > 0) {
            currentPP--;
            return true;
        }

        return false;
    }

    // restore pp to the maximum at the beginning of each battle
    public void restorePP() {
        currentPP = maxPP;
    }

    // each subclass must implement its own effect
    // the method receives the creature using the move and its target
    public abstract String apply(Creature user, Creature target);
}

