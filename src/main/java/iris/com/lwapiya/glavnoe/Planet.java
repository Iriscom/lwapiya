package iris.com.lwapiya.glavnoe;

import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;
import java.util.ArrayList;
import java.util.List;
public class Planet {
    private String n;
    private Vector3f p;
    private Vector3f s;
    private ResourceLocation t;
    private float[][] uv;
    private float or;
    private float os;
    private float ot;
    private float rp;
    private float sr = 0;
    private float a;
    private boolean is;
    private List<Moon> ms = new ArrayList<>();
    private float cot = 0;
    public static class GlowLayer {
        public float sm;
        public float a;
        public float r, g, b;
        public GlowLayer(float sm, float a, float r, float g, float b) {
            this.sm = sm;
            this.a = a;
            this.r = r;
            this.g = g;
            this.b = b;
        }
    }
    public static class Moon {
        public String n;
        public float ror;
        public float os;
        public float sm;
        public ResourceLocation t;
        public float rp;
        public float ot;
        public boolean r;
        public float[][] uv;
        private Vector3f p = new Vector3f(0, 0, 0);
        private float sr = 0;
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp, float ot, boolean r,
                    float[][] uv) {
            this.n = n;
            this.ror = ror;
            this.os = os;
            this.sm = sm;
            this.t = t;
            this.rp = rp;
            this.ot = ot;
            this.r = r;
            this.uv = uv;
        }
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp, float ot, float[][] uv) {
            this(n, ror, os, sm, t, rp, ot, false, uv);
        }
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp, float[][] uv) {
            this(n, ror, os, sm, t, rp, 0.0f, false, uv);
        }
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp, float ot) {
            this(n, ror, os, sm, t, rp, ot, false, null);
        }
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp) {
            this(n, ror, os, sm, t, rp, 0.0f, false, null);
        }
        public Moon(String n, float ror, float os, float sm,
                    ResourceLocation t, float rp, float ot, boolean r) {
            this(n, ror, os, sm, t, rp, ot, r, null);
        }
        public Vector3f gp() { return p; }
        public void sp(Vector3f pos) { this.p = pos; }
        public float gsr() { return sr; }
        public void asr(float delta) { this.sr += delta; }
        public float gror() { return ror; }
        public float gos() { return os; }
        public float grp() { return rp; }
        public float gsm() { return sm; }
        public ResourceLocation gt() { return t; }
        public String gn() { return n; }
        public float got() { return ot; }
        public boolean ir() { return r; }
        public float[][] guv() { return uv; }
        public void suv(float[][] uv) { this.uv = uv; }
    }
    private final GlowLayer[] ggl = {
            new GlowLayer(1.15f, 0.35f, 1.0f, 0.9f, 0.5f),
            new GlowLayer(1.35f, 0.25f, 1.0f, 0.8f, 0.4f),
            new GlowLayer(1.6f, 0.18f, 1.0f, 0.7f, 0.3f),
            new GlowLayer(1.9f, 0.12f, 1.0f, 0.6f, 0.2f),
            new GlowLayer(2.3f, 0.08f, 1.0f, 0.5f, 0.15f)
    };
    public Planet(String n, Vector3f p, Vector3f s, ResourceLocation t, float[][] uv,
                  float or, float os, float ot, float rp, float a) {
        this.n = n;
        this.p = p;
        this.s = s;
        this.t = t;
        this.uv = uv;
        this.or = or;
        this.os = os;
        this.ot = ot;
        this.rp = rp;
        this.a = a;
        this.is = false;
    }
    public Planet(String n, Vector3f p, Vector3f s, ResourceLocation t, float[][] uv,
                  float a) {
        this.n = n;
        this.p = p;
        this.s = s;
        this.t = t;
        this.uv = uv;
        this.or = 0;
        this.os = 0;
        this.ot = 0;
        this.rp = 0;
        this.a = a;
        this.is = true;
    }
    public Planet(String n, Vector3f p, Vector3f s, ResourceLocation t, float[][] uv,
                  float or, float os, float ot, float rp, float a,
                  List<Moon> ms) {
        this(n, p, s, t, uv, or, os, ot, rp, a);
        this.ms = ms;
    }
    public String gn() { return n; }
    public Vector3f gp() { return p; }
    public Vector3f gs() { return s; }
    public ResourceLocation gt() { return t; }
    public float[][] guv() { return uv; }
    public float gor() { return or; }
    public float gos() { return os; }
    public float got() { return ot; }
    public float grp() { return rp; }
    public float gsr() { return sr; }
    public float ga() { return a; }
    public boolean is() { return is; }
    public GlowLayer[] ggl() { return ggl; }
    public List<Moon> gm() { return ms; }
    public void sp(Vector3f p) { this.p = p; }
    public void asr(float delta) { this.sr += delta; }
    public void ssr(float sr) { this.sr = sr; }
    public float gcot() { return cot; }
    public void scot(float t) { this.cot = t; }
    public void ump(float dt) {
        cot += dt;
        for (Moon m : ms) {
            float spd = m.os * (m.r ? -1 : 1);
            float ang = (float) Math.toRadians(spd * cot);
            float rad = s.x * m.ror;
            float ecc = 0.05f;
            float curRad = rad * (1 - ecc * (float)Math.cos(ang));
            float x = (float) (Math.cos(ang) * curRad);
            float z = (float) (Math.sin(ang) * curRad);
            float y = (float) (Math.sin(ang * 2) * rad * m.ot);
            m.sp(new Vector3f(p.x + x, p.y + y, p.z + z));
            m.asr(dt * 360.0f / m.rp * 0.2f);
        }
    }
}