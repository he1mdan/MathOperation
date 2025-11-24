package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        MathOperation addition = Integer::sum;

        StringManipulator toUpperCaseLambda = String::toUpperCase;
        Function<String, Integer> uppercaseCounter = StringListProcessor::countUppercase;
        Supplier<Integer> randomNumberSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);


        System.out.println("1. MathOperation (Додавання)");
        int resultAddition = addition.operate(15, 7);
        System.out.println("Результат 15 + 7: " + resultAddition);
        System.out.println("\n");

        System.out.println("2. StringManipulator (Верхній регістр)");
        String testStringLambda = "hello java world";
        String resultUpper = toUpperCaseLambda.manipulate(testStringLambda);
        System.out.println("Вхідний рядок: " + testStringLambda);
        System.out.println("Результат (верхній регістр): " + resultUpper);
        System.out.println("\n");

        System.out.println("3. Function/Посилання на статичний метод (CountUppercase)");
        String testStringRef = "Java Is Awesome";
        int uppercaseCount = uppercaseCounter.apply(testStringRef);
        System.out.println("Рядок: " + testStringRef);
        System.out.println("Кількість великих літер: " + uppercaseCount);
        System.out.println("\n");

        System.out.println("4. Supplier/Посилання на статичний метод (Random Number)");
        int randomNumber1 = randomNumberSupplier.get();
        int randomNumber2 = randomNumberSupplier.get();
        System.out.println("Випадкове число [1..100]: " + randomNumber1);
        System.out.println("Випадкове число [1..100]: " + randomNumber2);
    }
}