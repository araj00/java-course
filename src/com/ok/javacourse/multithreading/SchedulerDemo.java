package com.ok.javacourse.multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SchedulerDemo {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(3);

        scheduledExecutorService.schedule(() -> {
                    System.out.println("Schedule task after delay 5 seconds");
                },
                5 ,
                TimeUnit.SECONDS);

        scheduledExecutorService.scheduleAtFixedRate(() -> {
            System.out.println("Schedule Task after every 5 minute");
        },
                5,
                5,
                TimeUnit.SECONDS);

        scheduledExecutorService.scheduleWithFixedDelay(() -> {
            System.out.println("Schedule Task after 5 second of initial task completion");
        }, 5, 5, TimeUnit.SECONDS);

//    if we just use shutdown() on scheduler then some of the schedulers will not work because seheduler uses queue and on shutdown it closes that queue. Hence, stopping periodic tasks from enqueuing.

//      scheduledExecutorService.shutdown();
 
        scheduledExecutorService.schedule(scheduledExecutorService::shutdown, 20, TimeUnit.SECONDS);
    }
}
