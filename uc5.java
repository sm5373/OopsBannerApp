public class OOPSBannerApp {

    public static void main(String[] args) {

        // Define and initialize banner lines using inline array initialization
        String[] lines = {
            String.join(" ", " *** ", " *** ", " ***** ", " ***** "),
            String.join(" ", "*   *", "*   *", "*   * ", "*     "),
            String.join(" ", "*   *", "*   *", "*   * ", "*     "),
            String.join(" ", "*   *", "*   *", "***** ", "****  "),
            String.join(" ", "*   *", "*   *", "*     ", "    * "),
            String.join(" ", "*   *", "*   *", "*     ", "*   * "),
            String.join(" ", " *** ", " *** ", "*     ", " ***  ")
        };

        // Print banner using for-each loop
        for (String line : lines) {
            System.out.println(line);
        }
    }
}