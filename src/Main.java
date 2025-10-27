/*3 Написать метод, который принимает строку от пользователя, и если в этой строке есть число - выбрасывает исключение,
выводя пользователю сообщение: “Строка не должна содержать число!”*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String userInput = sc.nextLine();

        try {
            checkForNumbers(userInput);
            System.out.println("Строка корректна: " + userInput);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void checkForNumbers(String userInput) {
        char[] charArray = userInput.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (Character.isDigit(charArray[i])) {
                throw new IllegalArgumentException("Строка не должна содержать число!");
            }
        }
    }
}


