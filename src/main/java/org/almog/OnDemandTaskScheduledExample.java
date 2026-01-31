package org.almog;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Slf4j
public class OnDemandTaskScheduledExample {

    public void run() throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nowPlusTenSec = now.plusSeconds(5);
        Runnable reminderTask = () -> {
            log.info("On demand scheduled task!");
        };
        Long secondsDiffs = ChronoUnit.MILLIS.between(now, nowPlusTenSec);
        scheduler.schedule(reminderTask, secondsDiffs, TimeUnit.MILLISECONDS);

        /**
         * Initiates an orderly shutdown in which previously submitted
         * tasks are executed, but no new tasks will be accepted.
         * Invocation has no additional effect if already shut down.
         *
         */
        scheduler.shutdown();


        /**
         * Returns {@code true} if all tasks have completed following shut down.
         * Note that {@code isTerminated} is never {@code true} unless
         * either {@code shutdown} or {@code shutdownNow} was called first.
         */
        while (!scheduler.isTerminated()) {
            Thread.sleep(500);
            log.info("On demand scheduler isn't terminated yet");
        }
        log.info("On demand scheduler is indeed terminated");
    }
}
