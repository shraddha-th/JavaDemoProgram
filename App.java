
//your team is monitors api request.Every API request must have a timeout between 1 and 30
public class App {

    static void setTimeout(int seconds) {

        if (seconds < 1 || seconds > 30) {
            throw new IllegalArgumentException(
                    "Timeout must be between 1 and 30 seconds");
        }

        System.out.println("API timeout set to " + seconds + " seconds");
    }

    public static void main(String[] args) {

        try {
            setTimeout(50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Support system is running...");
    }
}