package com.blockworld.survival;

import android.os.Bundle;
import android.util.Log;

import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class AndroidLauncher extends AndroidApplication {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Thread.UncaughtExceptionHandler previousHandler =
            Thread.getDefaultUncaughtExceptionHandler();

        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            try {
                File directory = getExternalFilesDir(null);

                if (directory != null) {
                    File logFile = new File(directory, "crash-log.txt");

                    PrintWriter writer = new PrintWriter(
                        new FileWriter(logFile, true)
                    );

                    writer.println("BLOCK WORLD SURVIVAL 3D CRASH");
                    writer.println("Thread: " + thread.getName());
                    error.printStackTrace(writer);
                    writer.close();
                }

            } catch (Exception e) {
                Log.e("BlockWorldCrash", "Log save failed", e);
            }

            if (previousHandler != null) {
                previousHandler.uncaughtException(thread, error);
            }
        });

        AndroidApplicationConfiguration config =
            new AndroidApplicationConfiguration();

        config.useAccelerometer = false;
        config.useCompass = false;

        initialize(new MainGame(), config);
    }
}
