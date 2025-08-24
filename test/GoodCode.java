package test;

public class GoodCode {

    // Calculate the average of array elements (same as BadCode)
    private static double average(int[] array) {
        double sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum / array.length;
    }

    // Calculate standard deviation (same formula/order as BadCode, but computes average only once)
    private static double standardDeviation(int[] array) {
        double avg = average(array);
        double sumDeviationSquared = 0;
        for (int value : array) {
            sumDeviationSquared += Math.pow((value - avg), 2);
        }
        return Math.sqrt(sumDeviationSquared / array.length);
    }

    // Calculate squared distance from the standard deviation (same expression as BadCode)
    public static double[] distFromStdDev(int[] array) {
        double[] result = new double[array.length];
        double sd = standardDeviation(array); // compute once
        for (int i = 0; i < array.length; i++) {
            result[i] = Math.pow(array[i] - sd, 2);
        }
        return result;
    }
}
