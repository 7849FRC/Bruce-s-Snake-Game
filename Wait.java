public class Wait {
    Wait(int seconds) {
        try {
            Thread.sleep(seconds * 1000); // pause for 1 second
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
