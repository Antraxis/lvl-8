package com.shpp.p2p.cs.pkrmarenko.medExam;

import acm.graphics.GOval;
import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.util.HashMap;
import java.util.Map;

public class medExam extends WindowProgram {
    /** Random value generator used to position snowflakes. */
    RandomGenerator rand = new RandomGenerator();
    /** Number of snowflakes on the screen. */
    private final int NUMBER_OF_SNOWFLAKES_ON_SCREEN = 10;

    /** Stores the snowflake objects created by createScena(). */
    private final Map<Integer, snowFlake> snowObjects = new HashMap<>();

    /** Runs the main program steps. */
    public void run() {
        createScena();
        fallSnow();
    }


    /** Creates snowflakes at random horizontal positions and stores them in snowObjects. */
    private void createScena() {
        for (int i = 0; i < NUMBER_OF_SNOWFLAKES_ON_SCREEN; i++) {
            /** Creates a snowflake. */
            double cord_X = rand.nextDouble(0, getWidth());
            double cord_Y = 0;
            snowFlake snowFlake = new snowFlake();
            snowObjects.put(i, snowFlake.createdSnow(cord_X, cord_Y));
            add(snowFlake.getOval());


        }
    }

    /** Moves the snowflakes down the screen. */
    private void fallSnow() {
        double dx = 0.0;
        double dy = 0.0;
        while (true) {

            for (int i = 0; i < snowObjects.size(); i++) {
                snowFlake objectSnow = snowObjects.get(i);
                dy = objectSnow.getSpeedSnow();
                GOval snow = objectSnow.getOval();
                snow.move(dx, dy);

            }
            pause(30);

        }


    }
}
