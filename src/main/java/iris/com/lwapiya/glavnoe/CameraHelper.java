package iris.com.lwapiya.glavnoe;

public class CameraHelper {
    public static float normalizeAngle(float a) {
        a = a % 360;
        if (a < 0) a += 360;
        return a;
    }
    public static float calculateAlpha(float z, float fs, float fe) {
        if (z <= fs) return 0;
        if (z >= fe) return 1;
        return (z - fs) / (fe - fs);
    }
}