package zoo;

/**
 * Class representing a Snake, a specific type of Animal. Snakes are compatible
 * with Forest and Desert.
 */
public class Snake extends Animal {
	private boolean isVenomous;

	public Snake(String name, int age, boolean isVenomous) {
		super(name, age); // variables passed in from super classes
		this.isVenomous = isVenomous; // initializes isVenomous
	}

	public boolean isVenomous() {
		return isVenomous;
	}

	@Override
	public boolean isCompatibleWithHabitat(String habitatType) {
		if (habitatType == null) {
			return false; // if habitatType null,return false
		} else if (habitatType.equalsIgnoreCase("Forest")) {
			return true; // if habitatType is ignorecase forest// return true
		} else if (habitatType.equalsIgnoreCase("desert")) {
			return true; //// if habitatType is ignorecase desert// return true
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		String venomStatus = isVenomous ? "Venomous" : "Non-venomous";
		return getName() + " (" + getAge() + ")" + " (" + venomStatus + ")";
	}
}
