package moves;

// represents a move that applies a status effect to the target
public class StatusMove extends Move {

    private final StatusEffect effect;

    public StatusMove(String name, int maxPP, StatusEffect effect) {
        super(name, maxPP);

        if (effect == null) {
            throw new IllegalArgumentException("Status effect cannot be null");
        }

        this.effect = effect;
    }

    public StatusEffect getEffect() {
        return effect;
    }

    @Override
    public String apply(Creature user, Creature target) {
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        target.addStatus(effect);

        return user.getName() + " used " + getName()
                + " and applied " + effect.getName()
                + " to " + target.getName() + "!";
    }
}
