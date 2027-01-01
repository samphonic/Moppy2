package com.moppy.device.gui;

/**
 * Application entry point. Java refuses to launch a main class that extends
 * {@link javafx.application.Application} when JavaFX is on the classpath (as it is
 * in the packaged distribution), so this plain class starts it instead.
 */
public class Launcher {

    public static void main(String[] args) {
        MoppyDeviceGUI.main(args);
    }
}
