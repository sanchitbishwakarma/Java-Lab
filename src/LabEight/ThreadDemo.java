package LabEight;

// 👨‍🍳 Chef created by extending Thread (Chef + Recipe together)
class MyThread extends Thread {

    @Override
    public void run() {
        // 🍳 Cooking 5 dishes
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " 👉 cooking dish number: " + i);
            System.out.println(getName() + " current state: " + this.getState());

            try {
                Thread.sleep(1000); // 😴 Chef resting for 1 second
            } catch (InterruptedException e) {
                System.out.println(getName() + " got interrupted in kitchen!");
            }
        }
    }
}

// 📄 Recipe (only instructions, no chef yet)
class MyRunnable implements Runnable {

    @Override
    public void run() {
        // 🍵 Preparing 5 cups of tea
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName()
                    + " 👉 preparing tea cup: " + i);

            try {
                Thread.sleep(1000); // 😴 Short kitchen break
            } catch (InterruptedException e) {
                System.out.println("Recipe process interrupted!");
            }
        }
    }
}

public class ThreadDemo {

    public static void main(String[] args) {

        // 👨‍🍳 Chef who already knows cooking (extends Thread)
        MyThread chef1 = new MyThread();
        chef1.setName("Shantibai");
//        chef1.setPriority(Thread.MAX_PRIORITY);

        // 📄 Recipe created
        MyRunnable recipe = new MyRunnable();

        // 👨‍🍳 New chef hired and given recipe
        Thread chef2 = new Thread(recipe);
        chef2.setName("Rupa");
        chef2.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Before kitchen opens:");
        System.out.println("Chef-A state: " + chef1.getState());
        System.out.println("Chef-B state: " + chef2.getState());

        System.out.println("\nKitchen Opened! 🔥");

        chef1.start();  // 🏃 Chef-A starts cooking
        chef2.start();  // 🏃 Chef-B starts cooking

        try {
            chef1.join(); // Wait for Chef-A to finish
            chef2.join(); // Wait for Chef-B to finish
        } catch (InterruptedException e) {
            System.out.println("Restaurant manager interrupted!");
        }

        System.out.println("\nKitchen Closed 🍽️");
        System.out.println("Chef-A final state: " + chef1.getState());
        System.out.println("Chef-B final state: " + chef2.getState());
    }
}