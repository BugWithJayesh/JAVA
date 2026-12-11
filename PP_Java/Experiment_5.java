class SuperClass {
    void methodSuper() {
        System.out.println("I am a superclass method");
    }
}

class SubClass extends SuperClass {
    void methodSubClass() {
        System.out.println("I am a subclass method");
    }
}

class Experiment_5 {
    public static void main(String[] args) {
        SubClass obj = new SubClass();
        obj.methodSubClass();
        obj.methodSuper();
    }
}
