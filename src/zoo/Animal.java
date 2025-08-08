package zoo;

/**
 * Abstract base class representing an Animal in the zoo. Provides common
 * properties and methods for all animals.
 */
public abstract class Animal implements Comparable<Animal> {
	private String name;
	private int age;

	/**
	 * Constructs an Animal with the given name and age. <br>
	 * <br>
	 *
	 * Note: Any exception message is fine, but it should clearly describe the
	 * reason for the exception (e.g., "Name cannot be null." or "Age must be
	 * greater than 0.").
	 *
	 * @param name the name of the animal. Cannot be null.
	 * @param age  the age of the animal. Must be greater than 0.
	 * @throws IllegalArgumentException if name is null or age is less than or equal
	 *                                  to 0.
	 */
	public Animal(String name, int age) {
		this.name = name;
		this.age = age;
		if (name == null) {
			throw new IllegalArgumentException("Name cannot be null");
		}
		if (age <= 0) {
			throw new IllegalArgumentException("Age must be greater than 0");
		}
	}

	/**
	 * Gets the name of the animal.
	 *
	 * @return the name of the animal.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Gets the age of the animal.
	 *
	 * @return the age of the animal.
	 */
	public int getAge() {
		return age;
	}

	/**
	 * Increments the age of the animal by 1.
	 */
	public void incrementAge() {
		age++;
	}

	/**
	 * Abstract method to determine if the animal is compatible with a specific
	 * habitat.
	 *
	 * @param habitatType the type of habitat. If null, it will just return false
	 * @return true if the animal is compatible, false otherwise.
	 */
	public abstract boolean isCompatibleWithHabitat(String habitatType);

	/**
	 * Compares this animal to another based on name (case-insensitive) and then
	 * age. <br>
	 * <br>
	 *
	 * Note: Any exception message is fine, but it should clearly describe the
	 * reason for the exception (e.g., "Cannot compare to a null animal.").
	 *
	 * @param other the other animal to compare to. Can be null.
	 * @return a negative integer, zero, or a positive integer as this object is
	 *         less than, equal to, or greater than the specified object.
	 * @throws NullPointerException if the other animal is null.
	 */
	@Override
	public int compareTo(Animal other) {
		if (other == null) {
			throw new NullPointerException("Cannot compare to a null animal.");
		}
		// Compare names case-insensitively
		int nameComparison = this.name.compareToIgnoreCase(other.name);
		if (nameComparison == 0) {
			return Integer.compare(this.age, other.getAge());
		}
		// If names are equal, compare ages
		else {
			return nameComparison;
		}
	}

	/**
	 * Checks if this animal is equal to another object. Two animals are considered
	 * equal if they have the same name (case-insensitive) and age. <br>
	 * <br>
	 *
	 * Note: use getClass() not instanceof so you only consider animals of the same
	 * subtypes
	 *
	 * @param obj the object to compare to. Can be null.
	 * @return true if the objects are equal, false otherwise.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true; // Check if both references point to the same object
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false; // Null check and strict class equality check
		}
		Animal other = (Animal) obj; // Safe cast after class check
		return this.name.equals(other.name) && this.age == other.age;
	}

	/**
	 * Returns a string representation of the animal. Do not change this! For text
	 * of overridden toString see output of public test 9
	 *
	 * @return a string representation of the animal.
	 */
	@Override
	public String toString() {
		return name + " (" + age + ")";
	}
}
