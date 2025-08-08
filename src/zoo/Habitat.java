package zoo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Habitat {
	private Animal[][] habitatGrid; // 2D grid to store animals
	private String[] rowHabitatTypes; // Types for each row of habitatGrid
	int cols;
	String[] habitatTypes;
	private List<Animal> animals; // Track placed animals

	public Habitat(int cols, String[] habitatTypes) {
		if (cols < 1) {
			throw new IllegalArgumentException("Cols should be more 1 or more");
		}
		if (habitatTypes == null || habitatTypes.length == 0) {
			throw new IllegalArgumentException("Habitat Types cannot be null or empty");
		}
		this.cols = cols;
		this.habitatTypes = habitatTypes.clone(); // copy of habitat types
		this.habitatGrid = new Animal[habitatTypes.length][cols];
		this.animals = new ArrayList<>();
	}
	//// return for cols in other classes
//	public int getCols() {
//		return cols;

	// return for habitatTypes in other classes
	// public String[] getHabitatTypes() {
	// return habitatTypes.clone();
	// }
	public boolean placeAnimal(Animal animal) {
		if (animals.contains(animal)) {
			return false; // Animal is already in the habitat
		}

		for (int row = 0; row < habitatGrid.length; row++) {
			for (int col = 0; col < cols; col++) {
				if (habitatGrid[row][col] == null) {
					// makes sure the animal is matches with the habitat before placing it
					if (animal.isCompatibleWithHabitat(habitatTypes[row])) {
						habitatGrid[row][col] = animal; // Place the animal in the grid
						animals.add(animal); // Add the animal to the list
						return true;
					}
				}
			}
		}
		return false; // No space or not a compatible habitat found
	}

	public boolean placeAnimalAt(Animal animal, int row, int col) {
		if (row < 0 || row >= habitatGrid.length || col < 0 || col >= cols || habitatGrid[row][col] != null) {
			return false; // Invalid position or already occupied
		}

		// Check if the habitat is compatible with the animal
		if (animal.isCompatibleWithHabitat(habitatTypes[row])) {
			habitatGrid[row][col] = animal; // Place the animal at the specified location
			animals.add(animal); // Add the animal to the list
			return true;
		}

		return false; // Not a compatible habitat
	}

	public boolean removeAnimal(Animal animal) {
		for (int row = 0; row < habitatGrid.length; row++) {
			for (int col = 0; col < cols; col++) {
				if (habitatGrid[row][col] != null && habitatGrid[row][col].equals(animal)) {
					habitatGrid[row][col] = null; // Remove the animal from the grid
					animals.remove(animal); // Remove the animal from the list
					return true;
				}
			}
		}
		return false; // animal not found
	}

	public Animal getAnimal(int row, int col) {
		if (row < 0 || row >= habitatGrid.length || col < 0 || col >= cols) {
			return null;
		}
		return habitatGrid[row][col];
	}

	public String displayGrid() {
		StringBuilder displayGrid = new StringBuilder();
		for (int row = 0; row < habitatGrid.length; row++) {
			displayGrid.append("["); // Start row
			for (int col = 0; col < habitatGrid[row].length; col++) {
				if (habitatGrid[row][col] == null) {
					displayGrid.append("null");
				} else {
					displayGrid.append(habitatGrid[row][col].toString()); // Correctly formats animal output
				}
				if (col < cols - 1) { // Add comma if its not the last column
					displayGrid.append(", ");
				}
			}
			displayGrid.append("]"); // End row
			if (row < habitatGrid.length - 1) { // Add newline if its not the last row
				displayGrid.append("\n");
			}
		}
		return displayGrid.toString();
	}
}