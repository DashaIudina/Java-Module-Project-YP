import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Iterator;


public class Main { //в этом классе считывание пользовательского ввода и основные коммуникации с другимиклассами
    public static void main(String[] args) {
        ArrayList<String> markaList = new ArrayList<>();
        markaList.add("Тайота");
        markaList.add("Ферари");
        markaList.add("Порше");
        Scanner scanner = new Scanner(System.in);
        String markaAuto = scanner.nextLine().trim();
       while (true) {
           System.out.println("Введите название машины (Тайота, Феррари или Порше)...");
           if (markaAuto.isEmpty()) {
               System.out.println("Название не может быть пустым");
               return;
           }
           if (!markaList.contains(markaAuto)) {
               System.out.println("Такой марки нет в списке. Допустимые варианты: " + markaAuto);
               continue;
           }
           break;
       }

        int speed; //использование ИИ, не разобралась с проверкой после ввода целых чисел
        String line;
        while (true) {
            System.out.print("Введите дистанцию: ");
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
            if (speed <0 || speed >250) {
                System.out.println("Скорость не может быть ниже 0 и выше 250 км/ч");
                continue;
            }
            break;
        }
     Drive drive = new Drive();
     Drive.addCar(markaAuto, speed);
    }

}
