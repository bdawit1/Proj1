package zoo;

/**
 * Represents an Eagle, a specific type of Animal. Eagles have an additional
 * field for wingspan and are compatible with "Mountain" and "Forest" habitats.
 */
public class Eagle extends Animal {
	private double wingspan;

	public Eagle(String name, int age, double wingspan) {
		super(name, age);
		if (wingspan < 1.5 || wingspan > 3.0) {
			throw new IllegalArgumentException("Wingspan must be between 1.5 and 3 meters inclusive");
		}

		this.wingspan = wingspan;
		if (name == null || age < 0) {
			throw new IllegalArgumentException("Invalid");
		}
	}

	public double getWingspan() {
		return wingspan; // wingspan of the eagle
	}

	@Override
	public boolean isCompatibleWithHabitat(String habitatType) {
		if (habitatType == null) {
			return false;
		} else if (habitatType.equalsIgnoreCase("Mountain")) {
			return true;
		} else if (habitatType.equalsIgnoreCase("Forest")) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		return getName() + " (" + getAge() + ") [Wingspan: " + getWingspan() + " meters]";
	}
}
