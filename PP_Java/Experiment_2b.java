class Experiment_2b {
    static int a = 10;

    void fun() {
        int b = 10;
        System.out.println(a + " " + b);
        ++a; 
        ++b;
    }

    public static void main(String args[]) {
        Experiment_2b obj = new Experiment_2b();
        obj.fun();
        obj.fun();
        obj.fun();
    }
}
