package moves;

// stores effectiveness multipliers in a table
// rows represent move types and columns represent target types
public final class TypeChart {

    private TypeChart() {
    }

    private static final double[][] EFFECTIVENESS = {
            {1.0, 0.5, 2.0},  // FIRE against FIRE, WATER, GRASS
            {2.0, 1.0, 0.5},  // WATER against FIRE, WATER, GRASS
            {0.5, 2.0, 1.0}   // GRASS against FIRE, WATER, GRASS
    };

    public static double getMultiplier(Type moveType, Type targetType) {
        if (moveType == null || targetType == null) {
            throw new IllegalArgumentException("Types cannot be null");
        }
        return EFFECTIVENESS[moveType.ordinal()][targetType.ordinal()];
    }
}
