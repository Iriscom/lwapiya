package iris.com.lwapiya.glavnoe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StarGenerator {
    private static final int STAR_COUNT = 800;
    public static List<Star2D> generateStars() {
        Random r = new Random(42);
        List<Star2D> stars = new ArrayList<>();
        for (int i = 0; i < STAR_COUNT; i++) {
            float x = r.nextFloat(), y = r.nextFloat();
            float sz = 0.25f + r.nextFloat() * 0.6f;
            float a = 0.2f + r.nextFloat() * 0.3f;
            float rd, gd, bd;
            float ct = r.nextFloat();
            if (ct < 0.7f) {
                rd = 0.7f + r.nextFloat() * 0.3f;
                gd = 0.7f + r.nextFloat() * 0.3f;
                bd = 0.8f + r.nextFloat() * 0.2f;
            } else if (ct < 0.85f) {
                rd = 0.9f + r.nextFloat() * 0.1f;
                gd = 0.6f + r.nextFloat() * 0.3f;
                bd = 0.3f + r.nextFloat() * 0.2f;
            } else {
                rd = 0.7f + r.nextFloat() * 0.3f;
                gd = 0.3f + r.nextFloat() * 0.3f;
                bd = 0.2f + r.nextFloat() * 0.2f;
            }

            if (r.nextFloat() < 0.015f) {
                rd = 1.0f; gd = 1.0f; bd = 1.0f;
                sz *= 1.5f;
                a = 0.6f;
            }
            float ts = 0.2f + r.nextFloat() * 1.5f;
            float tp = (float)(r.nextDouble() * 2 * Math.PI);
            stars.add(new Star2D(x, y, sz, rd, gd, bd, ts, tp, a));
        }
        return stars;
    }
}