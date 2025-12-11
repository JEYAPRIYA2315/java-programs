import java.time.LocalTime;

class time {
    public static void main(String[] args) {
        LocalTime t = LocalTime.now();
        System.out.println(t.getHour() + ":" + t.getMinute() + ":" + t.getSecond());
    }
}
