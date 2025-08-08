package zoo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Zoo {
	private Habitat habitat;
	private List<Animal> animals;

	public Zoo(int cols, String[] habitatTypes) {
		if (habitatTypes == null || cols < 1 || habitatTypes.length == 0) {
			throw new IllegalArgumentException("Invalid habitat.");
		}
		this.habitat = new Habitat(cols, habitatTypes);
		this.animals = new ArrayList<>();
	}

	public String addAnimal(Animal animal, Integer row, Integer col) {
		if (animal == null) {
			return "Invalid animal.";
		}
		if (animals.contains(animal)) {
			return "Failed to place " + animal.getName() + " at row " + row + ", col " + col + ".";
		}
		boolean placed;
		if (row == null || col == null) {
			placed = habitat.placeAnimal(animal);// Place animal in first available spot
		} else {
			placed = habitat.placeAnimalAt(animal, row, col); // Place animal at specified position
		}

		if (placed) {
			animals.add(animal);// Adds the animal to the zoo's list
			return animal.getName() + " has been added to the zoo.";
		}
		return "Failed to place " + animal.getName() + " at row " + row + ", col " + col + ".";
	}

	public String showAllAnimals() {
		if (animals.isEmpty()) {
			return "No animals in the zoo."; // no animals to display
		}
		List<Animal> sortedAnimals = new ArrayList<>(animals);// Copy the animals list
		Collections.sort(sortedAnimals);// Sort the animals alphabetically
		StringBuilder allAnimals = new StringBuilder("Animals in the Zoo:\n");
		for (Animal animal : sortedAnimals) {
			allAnimals.append(animal).append("\n");// Append each animal to the result and the next line after

		}
		return allAnimals.toString().trim();
	}

	public String showHabitat() {
		StringBuilder shabitat = new StringBuilder("Zoo Habitat:\n");
		shabitat.append(habitat.displayGrid()); // Display the habitat's grid
		return shabitat.toString();
	}

	public void sortAnimals() {
		// if (animals != null) {
		Collections.sort(animals);
		// }
	}

	public String findAnimalsByType(Class<?> type) {
		StringBuilder string = new StringBuilder("Finding Animals of Type: " + type.getSimpleName() + "\n");
		for (Animal animal : animals) {
			if (type.isInstance(animal)) {
				string.append(animal).append("\n");
			}
		}
		return string.toString();
	}

	public Snake[] findVenomousSnakes() {
		List<Snake> venomousSnakes = new ArrayList<>();
		for (Animal animal : animals) {
			if (animal instanceof Snake && ((Snake) animal).isVenomous()) {
				venomousSnakes.add((Snake) animal); // Add venomous snakes to the list
			}
		}
		return venomousSnakes.toArray(new Snake[0]);// Return the list as an array
	}

}