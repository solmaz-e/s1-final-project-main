public class SnowmanMain {
    public static void main(String[] args) {
        Snowman s = new Snowman();
        s.getWord();
        s.setUpStringForUser();
        System.out.println(s.test());
        System.out.println(s.getUserString());
        System.out.println(s.update());
    }
}
