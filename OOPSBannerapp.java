public class OOPSBannerapp {

    public static void main(String[] args) {

        // Declare and initialize array in a single step
        String[] banner = {
                String.join("", "*","*","*","*","*","*","*","*","*","*","*","*","*","*","*","*","*"),
                String.join("", "*", "   OOPS BANNER APP   ", "*"),
                String.join("", "*", "   JAVA PROGRAM      ", "*"),
                String.join("", "*", "   ARRAY INIT UC5    ", "*"),
                String.join("", "*", "   USING STRING.JOIN ", "*"),
                String.join("", "*", "   ENHANCED LOOP     ", "*"),
                String.join("", "*","*","*","*","*","*","*","*","*","*","*","*","*","*","*","*","*")
        };

        // Enhanced for loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}