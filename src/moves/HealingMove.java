package moves;

// represents a move that restores hp to the creature using it
public class HealingMove extends Move {

    private final int healingPower;

    public HealingMove(String name, int maxPP, int healingPower) {
        super(name, maxPP);

        if (healingPower <= 0) {
            throw new IllegalArgumentException("Healing power must be positive");
        }

        this.healingPower = healingPower;
    }

    public int getHealingPower() {
        return healingPower;
    }

    @Override
    public String apply(Creature user, Creature target) {
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        int oldHP = user.getCurrentHP();
        user.heal(healingPower);
        int restoredHP = user.getCurrentHP() - oldHP;

        return user.getName() + " used " + getName()
                + " and restored " + restoredHP + " HP!";
    }
}
