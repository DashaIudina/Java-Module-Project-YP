public class Auto { //данные название и скорость авто
    String markaAuto;
    int speed;
    public Auto (String markaAuto, int speed) {
        this.speed = speed;
        this.markaAuto = markaAuto;
    }
    public int getSpeed () {
        return speed;
    }
    public String getMarkaAuto(){
        return markaAuto;
    }
}