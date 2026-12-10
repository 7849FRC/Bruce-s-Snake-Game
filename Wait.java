public class Wait {
    Wait(int miliseconds) {
        try {
            Thread.sleep(miliseconds); // pause for 1 second
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
