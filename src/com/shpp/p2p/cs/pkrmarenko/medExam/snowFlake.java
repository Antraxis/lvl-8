package com.shpp.p2p.cs.pkrmarenko.medExam;

import acm.graphics.GOval;
import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class snowFlake extends WindowProgram {
    /** The oval used to display the snowflake. */
    private GOval oval;
    /** The vertical speed of the snowflake. */
    private double speedSnow;

    /** Random value generator for snowflake properties. */
    RandomGenerator rand = new RandomGenerator();

    /** Creates a snowflake at the given coordinates with a random color, size, and speed. */
    public snowFlake createdSnow(double x, double y) {


        Color color = rand.nextColor();
        double sizeSnow = rand.nextDouble(20.0, 80.0);
        oval = new GOval(x, y, sizeSnow, sizeSnow);
        oval.setFillColor(color);
        oval.setFilled(true);
        speedSnow = rand.nextDouble(0.1, 0.5);
        return  this;
    }

    public double getSpeedSnow() {
        return speedSnow;
    }

    public GOval getOval() {
        return oval;
    }
}

