public class DiningPhilosophersFixed {
    private static final int NUM_PHILOSOPHERS = 5;
    private static final Object[] forks = new Object[NUM_PHILOSOPHERS];

    public static void main(String[] args) {
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            forks[i] = new Object();
        }

        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            final int id = i;
            new Thread(() -> philosopher(id), "Philosopher-" + id).start();
        }
    }

    private static void philosopher(int id) {
        int left = id;
        int right = (id + 1) % NUM_PHILOSOPHERS;

        while (true) {
            System.out.println("Philosopher-" + id + " is THINKING");
            sleep(400);

            if (id == NUM_PHILOSOPHERS - 1) {
                synchronized (forks[right]) {
                    System.out.println("Philosopher-" + id + " picked RIGHT fork " + right + " first");
                    sleep(200);
                    synchronized (forks[left]) {
                        System.out.println("Philosopher-" + id + " picked LEFT fork " + left + " → EATING");
                        sleep(1200);
                        System.out.println("Philosopher-" + id + " finished eating, put down both forks");
                    }
                }
            } else {
                synchronized (forks[left]) {
                    System.out.println("Philosopher-" + id + " picked LEFT fork " + left);
                    sleep(200);
                    synchronized (forks[right]) {
                        System.out.println("Philosopher-" + id + " picked RIGHT fork " + right + " → EATING");
                        sleep(1200);
                        System.out.println("Philosopher-" + id + " finished eating, put down both forks");
                    }
                }
            }
        }
    }

    private static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}