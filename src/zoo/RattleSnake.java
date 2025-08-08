package zoo;

public class RattleSnake extends Snake {
	private int rattleSegments;

	public RattleSnake(String name, int age, int rattleSegments) {
		super(name, age, true); // Calls the constructor of the snake class
		if (rattleSegments < 8 || rattleSegments > 13) {
			throw new IllegalArgumentException("Rattle segments must be between 8 and 13 inclusive.");
			// throws exception if rattlesnake is less than 8 or more than 13
		}
		this.rattleSegments = rattleSegments;
	}

	public int getRattleSegments() {
		return rattleSegments; // returns amount of rattlesnakes
	}

	// Returns a string representation of the rattlesnake including its venomous
	// status,

	@Override
	public String toString() {
		return getName() + " (" + getAge() + ") (Venomous)" + " [Rattle Segments: " + rattleSegments + "]";
	}

	@Override
	public boolean isCompatibleWithHabitat(String habitatType) {
		if (habitatType == null) {
			return false; // if habitat is null, return false
		}
		return habitatType.equalsIgnoreCase("desert") || habitatType.equalsIgnoreCase("savannah");
		// else return habitattype ignorecase desert or savannnah
	}
}
