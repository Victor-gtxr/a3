public class save {
    static int svp = 0;
    static int saveAt = 0;

    public static void game() {
        svp ++;

    }
    public static void svpause() {
        saveAt = svp;
    }
}