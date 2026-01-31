package org.almog;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;

public class SpringBootConsoleApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootConsoleApplication.class, args);
    }

    @Override
    public void run(String... args) throws InterruptedException {
        OnDemandTaskScheduledExample onDemandTaskScheduledExample = new OnDemandTaskScheduledExample();
        IntervalTaskExample intervalTaskExample = new IntervalTaskExample();

        intervalTaskExample.run();
        onDemandTaskScheduledExample.run();
    }
}