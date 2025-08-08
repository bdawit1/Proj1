package zoo;

/**
 * Class representing a Lion, a specific type of Animal. Lions are compatible
 * with the "Savannah" habitat type.
 */
public class Lion extends Animal {
	private boolean isAlpha;

	public Lion(String name, int age, boolean isAlpha) {
		super(name, age); // implements name for animal class
		this.isAlpha = isAlpha; // initializes Alpha.
		if (name == null || age < 0) { // if name is null or age is <0 throws exception
			throw new IllegalArgumentException("Invalid");
		}
	}

	public boolean isAlpha() {
		return isAlpha; // returns alpha if boolean is true
	}

	@Override
	public boolean isCompatibleWithHabitat(String habitatType) {
		if (habitatType == null) {
			return false; // if habitatType is null it returns false
		} else {
			return habitatType.equalsIgnoreCase("savannah"); // else it habitatType returns savannah
		}
	}

	@Override
	public String toString() {
		String alphaStatus = this.isAlpha ? "Alpha" : "Not Alpha";
		if (isAlpha) {
			return getName() + " (" + getAge() + ")" + " (" + alphaStatus + ")";// if is Alpha is true, alphaStatus will
																				// say Alpha, if false will say notalpha
		} else {
			return getName() + " (" + getAge() + ")";
		}
		// return getName() + " (" + getAge() +")"+ " (" + alphaStatus +")";

	}
}
