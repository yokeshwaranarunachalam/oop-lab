package expt8;
class Race implements Runnable {
    static boolean winnerDeclared = false;
    String runnerName;

    Race(String name) {
        runnerName = name;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            if (winnerDeclared) {
                return;
            }

            System.out.println(runnerName + " : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        synchronized (Race.class) {
            if (!winnerDeclared) {
                winnerDeclared = true;
                System.out.println(runnerName + " Wins the Race!");
            }
        }

        System.out.println(runnerName + " Finished!");
    }
}
public class Main811 {
    public static void main(String[] args) throws InterruptedException {
        Race r1 = new Race("Runner A");
        Race r2 = new Race("Runner B");

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        //t1.sleep(200);
        t2.start();
        //t2.sleep(600);
        t1.join();
        t2.join();
        System.out.println("****************");
		System.out.println("YOKESHWARAN A");
		System.out.println("2117250020528");
		System.out.println("****************");
    }
}
