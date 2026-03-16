package org.example;

import org.example.service.TrackerService;
import org.example.ui.AppRunner;

public class Main {
    public static void main(String[] args) {

        TrackerService service = new TrackerService();
        AppRunner runner = new AppRunner(service);
        runner.run();
    }
}