package moves;

// represents a move that causes damage to the target
public class DamageMove extends Move {

    private final Type type;
    private final int power;

    public DamageMove(String name, int maxPP, Type type, int power) {
        super(name, maxPP);

        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null");
        }
        if (power <= 0) {
            throw new IllegalArgumentException("Power must be positive");
        }

        this.type = type;
        this.power = power;
    }

    public Type getType() {
        return type;
    }

    public int getPower() {
        return power;
    }

    // applies the damage formula from the project guidelines
    public int calculateDamage(int attack, int defense, int level, Type targetType) {
        if (attack <= 0 || defense <= 0 || level <= 0) {
            throw new IllegalArgumentException("Attack, defense and level must be positive");
        }

        double multiplier = TypeChart.getMultiplier(type, targetType);
        double calculatedDamage = power * ((double) attack / defense)
                * multiplier * ((double) (level + 4) / 25);

        return Math.max(1, (int) Math.round(calculatedDamage));
    }

    @Override
    public String apply(Creature user, Creature target) {
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        int damageAmount = calculateDamage(
                user.getAtk(),
                target.getDef(),
                user.getLevel(),
                target.getType()
        );

        target.takeDamage(damageAmount);

        return user.getName() + " used " + getName()
                + " and caused " + damageAmount + " damage!";
    }
}
