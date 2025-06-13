public class MonitorAplicatie extends Thread {
    @Override
    public void run() {
        while (true) {
            System.out.println("[" + java.time.LocalTime.now().withNano(0) + "] Sistemul rulează normal.");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println("Monitorul a fost întrerupt.");
            }
        }
    }
}
