import java.util.ArrayList;
public class Drive { //рассчет и вывод лидера
    private static int time = 24;
    private static int distanceLider = 0;
    private static String lider = "";
    public static void addCar(String markaAuto, int speed) {
        Auto car = new Auto(markaAuto, speed);
        int distance = 0;
        for (int i = 1; i <= time; i++) {
            distance += speed; //дистанция конкретного круга
            System.out.println("В этот круг " + markaAuto + " проехала " + distance + " км");
        }
        if (distance > distanceLider) {
            lider = markaAuto;
            distanceLider = distance;
            System.out.println("Новый лидер: " + lider + " дистанция " + distanceLider);
        } else {
            System.out.println("Лидер не изменился " + lider + " дистанция " + distanceLider);
        }
    }
    public static void printLeader(){
            System.out.println("Итог гонки!!!");
            System.out.println("Лидер: " + lider + ", дистанция " + distanceLider + " км");
        }
    }
