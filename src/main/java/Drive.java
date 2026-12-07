import java.util.HashSet;
import java.util.Scanner;
import java.util.Iterator;
public class Drive { //рассчет и вывод лидера

    public static void addCar(String markaAuto, int speed) {
        int time = 24;
        int distanceLider = 0;
        String lider = "";
        Auto car = new Auto(markaAuto, speed);
        int distance = car.getSpeed() * time;
        for (int i = 1; i <= time; i++) {
            int distanceLap = i * speed;
            System.out.println("В этот круг " + markaAuto + " проехала " + distanceLap + " км");
        }
        if (distance > distanceLider) {
            lider = markaAuto;
            distanceLider = distance;
            System.out.println("Новый лидер: " + lider + " дистанция" + distanceLider);
        }
        else {
            System.out.println("Лидер не изменился " + lider + " дистанция" + distanceLider);
        }
    }
}
