package iris.com.lwapiya.glavnoe;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Vector3f;

public class RenderHelper {
    public static Vector3f[] getFaceNormals() {
        return new Vector3f[] {
                new Vector3f(0, 1, 0),
                new Vector3f(0, -1, 0),
                new Vector3f(-1, 0, 0),
                new Vector3f(0, 0, 1),
                new Vector3f(1, 0, 0),
                new Vector3f(0, 0, -1)
        };
    }
    public static float calculateLightLevel(Vector3f fn, Vector3f pp, Vector3f sunPos, boolean isSun) {
        if (isSun) return 1.0f;
        Vector3f ld = new Vector3f(sunPos.x - pp.x, sunPos.y - pp.y, sunPos.z - pp.z);
        float l = ld.length();
        if (l < 0.001f) return 0.5f;
        ld.x /= l;
        ld.y /= l;
        ld.z /= l;
        float dot = fn.dot(ld);
        return Math.max(0.2f, Math.min(1.0f, 0.2f + 0.8f * dot));
    }
    public static float getSunPulse(float pt) {
        return 0.85f + (float)Math.sin(pt * 2.0f) * 0.12f;
    }
}