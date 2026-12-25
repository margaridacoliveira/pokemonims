package moves;

// this class stores the effectiveness of each move type against each target type
// rows represent the move type and columns represent the target type
public class move_type {

    // table with the damage multiplier for each type combination
    private static final double[][] effectiveness = {
            {1.0, 0.5, 2.0},  // FIRE
            {2.0, 1.0, 0.5},  // WATER
            {0.5, 2.0, 1.0}   // GRASS
    };

    // returns the effectiveness multiplier for a given move type and target type
    public static double getMultiplier(Type moveType, Type targetType) {

        return effectiveness[moveType.ordinal()][targetType.ordinal()];
    }
}
