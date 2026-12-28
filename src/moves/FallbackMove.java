package moves;

// fallback attack used when all four regular moves have no pp left
public class FallbackMove extends Move {

    private static final int POWER = 20;

    public FallbackMove() {
        super("Fallback Attack");
    }

    @Override
    public String apply(Creature user, Creature target) {
        int attack = user.getAtk();
        int defense = target.getDef();
        int level = user.getLevel();

        if (attack <= 0 || defense <= 0 || level <= 0) {
            throw new IllegalArgumentException("Attack, defense and level must be positive");
        }

        // fallback always uses a type multiplier of 1
        double calculatedDamage = POWER * ((double) attack / defense)
                * 1.0 * ((double) (level + 4) / 25);

        int damageAmount = Math.max(1, (int) Math.round(calculatedDamage));
        target.takeDamage(damageAmount);

        return user.getName() + " used " + getName()
                + " and caused " + damageAmount + " damage!";
    }
}
