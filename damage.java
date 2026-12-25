package moves;

// this class represents moves that cause damage to the target
// it extends Move because it shares the common movement attributes and methods
public class damage extends Move {

    // attributes specific to damage moves
    private Type type;
    private int power;

    // constructor defines the name, maximum pp, type and power of the move
    public damage(String name, int maxPP, Type type, int power) {
        super(name, maxPP);

        if (power <= 0) {
            throw new IllegalArgumentException("Power must be positive");
        }

        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null");
        }

        this.type = type;
        this.power = power;
    }

    // getter to access the move type
    public Type getType() {
        return type;
    }

    // getter to access the move power
    public int getPower() {
        return power;
    }

    // calculates the damage using the formula defined in the project guidelines
    public int calculateDamage(int attack, int defense, int level, Type targetType) {

        if (defense <= 0) {
            throw new IllegalArgumentException("Defense must be positive");
        }

        double multiplier = TypeChart.getMultiplier(type, targetType);

        double damage = power
                * ((double) attack / defense)
                * multiplier
                * ((double) (level + 4) / 25);

        return Math.max(1, (int) Math.round(damage));
    }

    // applies the damage move to the target
    @Override
    public String apply(Creature user, Creature target) {

        // check if the move has pp available
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        // calculate the damage using the user's attack and target's defense
        int damageAmount = calculateDamage(
                user.getAtk(),
                target.getDef(),
                user.getLevel(),
                target.getType()
        );

        // apply the damage to the target
        target.takeDamage(damageAmount);

        return user.getName() + " used " + getName()
                + " and caused " + damageAmount + " damage!";
    }
}
