//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Задача 1
    System.out.println("\n\tЗадача 1\n");

    int[] inputArray1 = {15000, 22000, 18000, 30000, 12500};
    double[] outputArray1 = new double[4]; // [сумма, максимум, минимум, среднее]

    double sum1 = 0;
    int max1 = Integer.MIN_VALUE;
    int min1 = Integer.MAX_VALUE;

    for (int value : inputArray1) {
        sum1 += value;
        if (value > max1) max1 = value;
        if (value < min1) min1 = value;
    }
    double avg1 = sum1 / inputArray1.length;

    outputArray1[0] = sum1;
    outputArray1[1] = max1;
    outputArray1[2] = min1;
    outputArray1[3] = avg1;

    System.out.println("inputArray1 : " + Arrays.toString(inputArray1));
    System.out.println("outputArray1: " + Arrays.toString(outputArray1));

    // Задача 2
    System.out.println("\n\tЗадача 2\n");

    int[] inputArray2 = {45000, 32000, 28000, 51000, 39000};
    double[] outputArray2 = new double[inputArray2.length];

    int idx2 = 0;
    for (int salary : inputArray2) {
        outputArray2[idx2++] = salary * 0.13;
    }

    System.out.println("inputArray2 : " + Arrays.toString(inputArray2));
    System.out.println("outputArray2: " + Arrays.toString(outputArray2));

    // Задача 3
    System.out.println("\n\tЗадача 3\n");

    int[] inputArray3 = {4200, 6800, 5100, 4900, 7200};
    boolean[] outputArray3 = new boolean[inputArray3.length];

    int idx3 = 0;
    for (int bonus : inputArray3) {
        outputArray3[idx3++] = bonus > 5000;
    }

    System.out.println("inputArray3 : " + Arrays.toString(inputArray3));
    System.out.println("outputArray3: " + Arrays.toString(outputArray3));

    // Задача 4
    System.out.println("\n\tЗадача 4\n");

    int[] inputArray4 = {1200, -500, 3000, 1000, 800};
    boolean hasNegative = false;

    for (int balance : inputArray4) {
        if (balance < 0) {
            hasNegative = true;
            break;
        }
    }
    boolean[] outputArray4 = new boolean[]{!hasNegative};

    System.out.println("inputArray4 : " + Arrays.toString(inputArray4));
    System.out.println("outputArray4: " + Arrays.toString(outputArray4));

    // Задача 5
    System.out.println("\n\tЗадача 5\n");

    int[] inputArray5 = {100, -50, 200, 0, 150};
    int positiveCount = 0;

    for (int profit : inputArray5) {
        if (profit > 0) positiveCount++;
    }
    int[] outputArray5 = new int[]{positiveCount};

    System.out.println("inputArray5 : " + Arrays.toString(inputArray5));
    System.out.println("outputArray5: " + Arrays.toString(outputArray5));
}
