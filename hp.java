package moves;

// this class represents moves that restore hp to the creature using them
// it extends Move because it shares the common movement attributes and methods
public class healing extends Move {

    // amount of hp restored by the move
    private int healingPower;

    // constructor defines the name, maximum pp and healing amount
    public healing(String name, int maxPP, int healingPower) {
        super(name, maxPP);

        if (healingPower <= 0) {
            throw new IllegalArgumentException("Healing power must be positive");
        }

        this.healingPower = healingPower;
    }

    // getter to access the healing amount
    public int getHealingPower() {
        return healingPower;
    }

    // applies the healing move to the creature using it
    @Override
    public String apply(Creature user, Creature target) {

        // check if the move has pp available
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        // store the current hp before healing
        int oldHP = user.getCurrentHP();

        // restore hp without going above the maximum hp
        user.heal(healingPower);

        // calculate the actual amount of hp restored
        int restoredHP = user.getCurrentHP() - oldHP;

        return user.getName() + " used " + getName()
                + " and restored " + restoredHP + " HP!";
    }
}
