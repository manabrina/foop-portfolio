public class Abrina {
    public static void main(String[] args) {
        int seconds = 4000;
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + secs + " sec");

        int q1 = 85, q2 = 90, q3 = 78;
        double average = (double) (q1 + q2 + q3) / 3;
        System.out.println("Average of " + q1 + ", " + q2 + ", " + q3 + " = " + average);

        boolean isEven = seconds % 2 == 0;
        System.out.println("Is " + seconds + " even? " + isEven);
    }
}