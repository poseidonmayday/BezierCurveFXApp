package com.ru.vsu.cs.cg26.hudyakov_v_a.bezier;

public class BezierCurve {

    // Алгоритм де Кастельжо для одной координаты (X или Y).
    public static double coordinate(double[] values, double t) {
        double[] work = values.clone();

        for (int count = work.length - 1; count > 0; count--) {
            for (int i = 0; i < count; i++) {
                work[i] = (1 - t) * work[i] + t * work[i + 1];
            }
        }

        return work[0];
    }
}
