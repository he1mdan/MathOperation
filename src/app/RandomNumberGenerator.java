package app;

import java.util.Random;

class RandomNumberGenerator {
    private static final Random RANDOM = new Random();

    public static int generateRandomNumber(int min, int max) {
        // Генерує випадкове число у діапазоні [min, max]
        return RANDOM.nextInt(max - min + 1) + min;
    }
}