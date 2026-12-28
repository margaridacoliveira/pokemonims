package moves;

// this class represents moves that apply status effects to the target
// it extends Move because it shares the common movement attributes and methods
public class status extends Move {

    // status effect applied by this move
    private StatusEffect effect;

    // constructor defines the name, maximum pp and status effect
    public status(String name, int maxPP, StatusEffect effect) {
        super(name, maxPP);

        if (effect == null) {
            throw new IllegalArgumentException("Status effect cannot be null");
        }

        this.effect = effect;
    }

    // getter to access the status effect
    public StatusEffect getEffect() {
        return effect;
    }

    // applies the status effect to the target
    @Override
    public String apply(Creature user, Creature target) {

        // check if the move has pp available
        if (!usePP()) {
            return getName() + " has no PP left!";
        }

        // apply the status effect to the target
        target.addStatus(effect);

        return user.getName() + " used " + getName()
                + " and applied " + effect.getName()
                + " to " + target.getName() + "!";
    }
}
