public class Engine {
    private boolean running;

    void start() {
        running = true;
    }

    void stop() {
        running = false;
    }

    boolean isRunning() {
        return running;
    }
}
