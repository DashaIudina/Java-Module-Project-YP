import java.util.ArrayList;
import java.util.Scanner;


public class Main { //в этом классе считывание пользовательского ввода и основные коммуникации с
                    // другими классами
    public static void main(String[] args) {
        ArrayList<String> markaList = new ArrayList<>();
        markaList.add("Тайота");
        markaList.add("Феррари");
        markaList.add("Порше");

        Scanner scanner = new Scanner(System.in);
        String markaAuto = "";

        for (int j=1; j<=3; j++) {
            System.out.println("Марка машины " + j);
            while (true) {
                System.out.println("Введите название машины (Тайота, Феррари или Порше):");
                markaAuto = scanner.nextLine().trim();
                if (markaAuto.isEmpty()) {
                    System.out.println("Название не может быть пустым");
                    continue;
                }
                if (!markaList.contains(markaAuto)) {
                    System.out.println("Такой марки нет в списке. Допустимые варианты: " + markaAuto);
                    continue;
                }
                break;
            }
            int speed = 0; //использование ИИ, не разобралась с проверкой после ввода целых чисел
            String line;
            System.out.println("Скорость машины " + j);
            while (true) {
                System.out.print("Введите скорость: ");
                line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    System.out.println("Строка не может быть пустой. Попробуйте ещё раз.");
                    continue;
                }
                if (!line.matches("\\d+")) {
                    System.out.println("Ошибка: можно вводить только целые положительные числа (без букв, точек, минусов).");
                   continue;
                }
                speed = Integer.parseInt(line);
                if (speed < 0 || speed > 250) {
                    System.out.println("Скорость не может быть ниже 0 и выше 250 км/ч");
                    continue;
                }
                break;
            }
            Drive.addCar(markaAuto, speed);
            Drive.printLeader();
        }
        }
     }

