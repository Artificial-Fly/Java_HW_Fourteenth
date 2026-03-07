package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static List<String> todo = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int operationNumber = 0;
        boolean isProgrammRunning = true;
        while (isProgrammRunning) {
            try {
                showOperations();
                operationNumber = scanner.nextInt();
                scanner.nextLine();
                switch (operationNumber) {
                    case 0:
                        isProgrammRunning = false;
                        break;
                    case 1:
                        insertIntoTodoList();
                        showTodoList();
                        break;
                    case 2:
                        showTodoList();
                        break;
                    case 3:
                        deleteFromTodoListByIndex();
                        showTodoList();
                        break;
                    case 4:
                        deleteFromTodoListByValue();
                        showTodoList();
                        break;
                    case 5:
                        deleteFromTodoListByKeyWord();
                        showTodoList();
                        break;
                    default:
                        System.out.println("такого номера операции не существует");
                }
                //System.out.println(todo);
            } catch (InputMismatchException e) {
                System.out.println("номер операции введен неправильно");
                break;
            }
        }
    }

    public static void insertIntoTodoList() {
        System.out.printf("Введите название задачи: ");
        todo.add(scanner.nextLine().trim());
        System.out.println("Добавлено!");
    }

    public static void showTodoList() {
        System.out.println("Ваш список дел: ");
        for (int i = 0; i < todo.size(); i++) {
            System.out.println(i + 1 + ". " + todo.get(i));
        }
        System.out.println();
    }

    public static void deleteFromTodoListByIndex() {
        System.out.printf("Введите номер для удаления: ");
        if (scanner.hasNextInt()) {
            int index = scanner.nextInt();
            if (index >= 1 && index <= todo.size()) {
                todo.remove(index - 1);
                System.out.println("Удалено!");
            } else {
                System.out.println("индекс введен неправильно");
            }
        } else {
            System.out.println("индекс введен неправильно");
        }
    }

    public static void deleteFromTodoListByValue() {
        System.out.printf("Введите задачу для удаления: ");
        String input = scanner.nextLine().trim();
        for (int i = 0; i < todo.size(); i++) {
            if (todo.get(i).equals(input)) {
                todo.remove(i);
            }
        }
    }

    public static void deleteFromTodoListByKeyWord() {
        System.out.printf("Введите ключевое слово: ");
        String input = scanner.nextLine().trim();
//        Iterator<String> iterator = todo.iterator();
//        while(iterator.hasNext()){
//            if(iterator.next().contains(input)){
//                iterator.remove();
//            }
//        }
        for (int i = todo.size() - 1; i >= 0; i--) {
            if (todo.get(i).contains(input)) {
                todo.remove(i);
            }
        }
    }

    public static void showOperations() {
        System.out.printf("""
                0. Выход из программы
                1. Добавить дело
                2. Показать дела
                3. Удалить дело по номеру
                4. Удалить дело по названию 
                5. Удалить по ключевому слову
                """);
        System.out.printf("Ваш выбор: ");
    }
}