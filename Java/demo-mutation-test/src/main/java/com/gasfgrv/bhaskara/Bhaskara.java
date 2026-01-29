package com.gasfgrv.bhaskara;

public class Bhaskara {

    public static double[] bhaskara(double a, double b, double c) {
        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            return new double[0];
        }

        double sqrt = Math.sqrt(delta);

        return new double[]{
                (-b + sqrt) / (2 * a),
                (-b - sqrt) / (2 * a)
        };
    }

}
