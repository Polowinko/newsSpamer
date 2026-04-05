package org.polowinko.newsspamer;

import org.polowinko.newsspamer.config.AppConfig;

public class NewsSummaryApplication {
    public static void main(String[] args) {
        System.out.println("Application started.");
        AppConfig config = AppConfig.fromEnv();
        System.out.println("City: " + config.getCity());
    }
}
