package org.example;

public class Main {

    static void main(String[] args)
            throws InterruptedException {

        AbstractProgram program = new AbstractProgram();

        Supervisor supervisor = new Supervisor(program);
        StateDaemon daemon = new StateDaemon(program);

        program.start();
        supervisor.start();
        daemon.start();

        supervisor.join();
        program.join();

        daemon.interrupt();
        daemon.join();

        System.out.println("Все потоки завершены");
    }
}