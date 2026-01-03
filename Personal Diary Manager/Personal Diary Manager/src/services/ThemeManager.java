package services;

import javafx.scene.Scene;

public class ThemeManager {

    private static boolean dark = false;

    public static void toggle(Scene scene) {
        scene.getStylesheets().clear();

        if (dark) {
            scene.getStylesheets().add("/styles/light.css");
        } else {
            scene.getStylesheets().add("/styles/dark.css");
        }

        dark = !dark;
    }
}
