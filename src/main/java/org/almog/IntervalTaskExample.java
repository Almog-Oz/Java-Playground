package org.almog;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Slf4j
public class IntervalTaskExample {
    public void run() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

        Runnable intervalScheduledTask = () -> log.info("This is an Interval scheduled task");
        scheduler.scheduleAtFixedRate(intervalScheduledTask, 0, 1, TimeUnit.SECONDS);
    }
}
