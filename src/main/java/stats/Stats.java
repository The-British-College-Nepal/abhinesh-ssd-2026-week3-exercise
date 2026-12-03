package stats;

/**
 * Calculates statistical metrics from a dynamic collection of integer values.
 *
 * @author Abhinesh
 */
public class Stats {
	private int[] numbers;
	private int count;

	/**
	 * Creates a Stats object that can hold a fixed number of values.
	 *
	 * @param capacity the maximum number of values that can be stored
	 */
	public Stats(int capacity) {
		this.numbers = new int[capacity];
		this.count = 0;
	}

	/**
	 * Adds an integer value to the collection if there is space left.
	 *
	 * @param value the integer value to append
	 */
	public void addValue(int value) {
		if (count < numbers.length) {
			numbers[count] = value;
			count++;
		}
	}

	/**
	 * Returns how many values have been added so far.
	 *
	 * @return the number of values added
	 */
	public int getCount() {
		return count;
	}

	/**
	 * Calculates the sum of all added values.
	 *
	 * @return the total of all added values
	 */
	public int getTotal() {
		int total = 0;
		for (int i = 0; i < count; i++) {
			total += numbers[i];
		}
		return total;
	}

	/**
	 * Calculates the average of all added values.
	 *
	 * @return the average of all added values as a double
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added to calculate statistics.");
		}
		return getTotal() / (double) count;
	}

	/**
	 * Finds the largest added value.
	 *
	 * @return the maximum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added to calculate statistics.");
		}
		int max = numbers[0];
		for (int i = 1; i < count; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}
		return max;
	}

	/**
	 * Finds the smallest added value.
	 *
	 * @return the minimum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added to calculate statistics.");
		}
		int min = numbers[0];
		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}
		return min;
	}
}