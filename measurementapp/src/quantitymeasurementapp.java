public class QuantityMeasurementApp {

    // Inner class representing Feet measurement
    static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Getter (optional)
        public double getValue() {
            return value;
        }

        // Override equals() method
        @Override
        public boolean equals(Object obj) {
            // Check same reference (reflexive)
            if (this == obj) return true;

            // Check null and type
            if (obj == null || getClass() != obj.getClass()) return false;

            // Cast safely
            Feet other = (Feet) obj;

            // Compare double values properly
            return Double.compare(this.value, other.value) == 0;
        }

        // Optional: override hashCode when equals is overridden
        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    // Main method to test functionality
    public static void main(String[] args) {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        boolean isEqual = feet1.equals(feet2);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + isEqual + ")");
    }
}