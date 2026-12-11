class Experiment_11 extends Thread {
    public void run() {
        System.out.println("Thread is running");
        try {
            Thread.sleep(1000);
            System.out.println("Thread is in Timed Waiting state");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread has finished execution");
    }

    public static void main(String[] args) {
        Experiment_11 t1 = new Experiment_11();
        System.out.println("Thread state after creation: " + t1.getState());
        t1.start();
        System.out.println("Thread state after calling start(): " + t1.getState());
        try {
            Thread.sleep(500);
            System.out.println("Thread state while running: " + t1.getState());
            t1.join();
            System.out.println("Thread state after completion: " + t1.getState());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
