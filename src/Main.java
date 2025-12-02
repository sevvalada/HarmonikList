
public class Main {
    public static void main(String[] args) {
        double[] list = {1, 4, 6, 1, 8, 2, 8, 78, 6};
        double harmonikSeri = 0.0;

        for (int i = 0; i < list.length; i++) {
            harmonikSeri += 1 / list[i];
        }

        double harmonikOrtalama = list.length / harmonikSeri;
        System.out.println(harmonikOrtalama);
    }
}
