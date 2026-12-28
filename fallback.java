package moves;

// this class represents the fallback attack
// it is used when the creature has no pp left in its four moves
public class fallback extends Move {

    // constructor defines the fallback attack
    public fallback() {
        super("Fallback Attack", 1);
    }

    // applies the fallback attack to the target
    @Override
    public String apply(Creature user, Creature target) {

        // calculate damage using power 20 and multiplier 1
        double damage = 20
                * ((double) user.getAtk() / target.getDef())
                * 1.0
                * ((double) (user.getLevel() + 4) / 25);

        int damageAmount = Math.max(1, (int) Math.round(damage));

        // apply damage to the target
        target.takeDamage(damageAmount);

        return user.getName() + " used Fallback Attack"
                + " and caused " + damageAmount + " damage!";
    }
}
