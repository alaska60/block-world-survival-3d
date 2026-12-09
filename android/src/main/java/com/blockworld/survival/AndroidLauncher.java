package com.blockworld.survival;

import android.os.Bundle;
import android.widget.Toast;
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

        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            try {
                File logFile = new File(
                    getExternalFilesDir(null),
                    "crash-log.txt"
                );

                PrintWriter writer = new PrintWriter(
                    new FileWriter(logFile, true)
                );

                writer.println("BLOCK WORLD SURVIVAL 3D CRASH");
                writer.println("Thread: " + thread.getName());
                error.printStackTrace(writer);
                writer.close();

                Log.e("BlockWorldCrash", "App crashed", error);

            } catch (Exception e) {
                Log.e("BlockWorldCrash", "Could not save crash log", e);
            }
        });

        AndroidApplicationConfiguration config =
            new AndroidApplicationConfiguration();

        config.useAccelerometer = false;
        config.useCompass = false;

        initialize(new MainGame(), config);
    }
}
