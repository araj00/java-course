package com.ok.javacourse.multithreading;

class Pen {
    public synchronized void writePenWithPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is writing with pen- " + this + " and trying to use paper -" + paper);
        paper.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() + " is finished writing with pen");
    }
}

class Paper {
    public synchronized void writePaperWithPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is writing with paper- " + this + " and trying to use pen -" + pen);
        pen.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() + " is finished writing with paper");
    }
}

class Task1 implements Runnable {
    private Pen pen;
    private Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        pen.writePenWithPaper(paper);
    }
}

class Task2 implements Runnable {
    private final Pen pen;
    private final Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        synchronized (pen){
            paper.writePaperWithPen(pen);
        }
    }
}

public class Deadlock {
    public static void main(String[] args) throws InterruptedException {
        Paper paper = new Paper();
        Pen pen = new Pen();

        Task1 task1 = new Task1(pen, paper);
        Task2 task2 = new Task2(pen, paper);

        Thread thread1 = new Thread(task1, "t1");
        Thread thread2 = new Thread(task2, "t2");

        thread1.start();
        thread2.start();

    }
}
