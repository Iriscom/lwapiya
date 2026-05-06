package iris.com.lwapiya;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import iris.com.lwapiya.glavnoe.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import java.util.ArrayList;
import java.util.List;
public class SolarSystemScreen extends Screen {
    private float trx = 30.0f;
    private float try_ = 45.0f;
    private float crx = 30.0f;
    private float cry = 45.0f;
    private float crx_c = 30.0f;
    private float cry_c = 45.0f;
    private float tz = 50.0f;
    private float cz = 50.0f;
    private float minz = 1.0f;
    private float maxz = 500.0f;
    private float zs = 0.05f;
    private float smz = 50.0f;
    private float mfs = 20.0f;
    private float mfe = 40.0f;
    private float mofs = 25.0f;
    private float mofe = 45.0f;
    private Vector3f tcp = new Vector3f(0, 0, 0);
    private Vector3f ccp = new Vector3f(0, 0, 0);
    private Vector3f sp = new Vector3f(0, 0, 0);
    private float ips = 0.15f;
    private float sips = 0.08f;
    private boolean id = false;
    private boolean ip = false;
    private float lmx = 0;
    private float lmy = 0;
    private float brs = 0.5f;
    private float bps = 0.5f;
    private final List<Planet> ps = new ArrayList<>();
    private Planet sun;
    private float ct = 0;
    private float pt = 0;
    private long lt = System.currentTimeMillis();
    private Planet hp = null;
    private Planet sp_ = null;
    private Planet.Moon hm = null;
    private Planet.Moon sm = null;
    private Planet ppm = null;
    private Planet pfsm = null;
    private InfoPanel ipnl = new InfoPanel();
    private Minecraft mc;
    private boolean tm = false;
    private boolean tmm = false;
    private Planet tp = null;
    private Planet.Moon tmoon = null;
    private Planet pptm = null;
    private Vector3f toff = new Vector3f(0, 0, 0);
    private float trx_t = 30.0f;
    private float try_t = 45.0f;
    private float tz_t = 60.0f;
    private List<Star2D> stars = new ArrayList<>();
    private float lastCz = 50.0f;
    private static class HoverObject {
        enum Type { PLANET, MOON }
        Type type;
        Planet planet;
        Planet.Moon moon;
        Planet parentPlanet;
        float distanceToCamera;
        HoverObject(Planet p, float dist) {
            type = Type.PLANET;
            planet = p;
            distanceToCamera = dist;
        }
        HoverObject(Planet.Moon m, Planet parent, float dist) {
            type = Type.MOON;
            moon = m;
            parentPlanet = parent;
            distanceToCamera = dist;
        }
    }
    protected SolarSystemScreen() {
        super(Component.literal("3D Solar System"));
        this.mc = Minecraft.getInstance();
        initSystem();
        stars = StarGenerator.generateStars();
    }
    private void initSystem() {
        float[][] puv = UVHelper.generatePlanetUV();
        float[][] muv = UVHelper.generateMoonUV();
        sun = SolarSystemBuilder.createSun(puv);
        ps.addAll(SolarSystemBuilder.createPlanets(puv, muv));
    }
    private void renderStars(GuiGraphics gg, float panX, float panY) {
        for (Star2D s : stars) {
            float tw = 0.5f + 0.5f * (float) Math.sin(pt * s.ts + s.tp);
            float a = s.a * (0.5f + tw * 0.5f);
            float bri = 0.6f + tw * 0.4f;
            int r = (int)(Math.min(1.0f, s.r * bri) * 255);
            int g = (int)(Math.min(1.0f, s.g * bri) * 255);
            int b = (int)(Math.min(1.0f, s.b * bri) * 255);
            int col = (((int)(a * 255)) << 24) | (r << 16) | (g << 8) | b;
            float x = s.x * this.width + panX;
            float y = s.y * this.height + panY;
            while (x < 0) x += this.width;
            while (x >= this.width) x -= this.width;
            while (y < 0) y += this.height;
            while (y >= this.height) y -= this.height;
            gg.fill((int)(x - s.sz), (int)(y - s.sz), (int)(x + s.sz), (int)(y + s.sz), col);
        }
    }
    private float getStarPanX() {
        float rot = cry_c - 45.0f;
        return rot * 2.5f;
    }

    private float getStarPanY() {
        float rot = crx_c - 30.0f;
        return rot * 2.0f;
    }

    private float getCameraPanX() {
        return -tcp.x * 0.03f;
    }

    private float getCameraPanY() {
        return -tcp.y * 0.02f;
    }

    private void interpolateCamera() {
        float a = ips;
        float rxd = trx - crx;
        if (rxd > 180) rxd -= 360;
        if (rxd < -180) rxd += 360;
        float ryd = try_ - cry;
        if (ryd > 180) ryd -= 360;
        if (ryd < -180) ryd += 360;
        crx += rxd * a;
        cry += ryd * a;
        float cxd = trx - crx_c;
        if (cxd > 180) cxd -= 360;
        if (cxd < -180) cxd += 360;
        crx_c += cxd * a;
        float cyd = try_ - cry_c;
        if (cyd > 180) cyd -= 360;
        if (cyd < -180) cyd += 360;
        cry_c += cyd * a;
        cz = cz + (tz - cz) * a;
        ccp.x += (tcp.x - ccp.x) * a;
        ccp.y += (tcp.y - ccp.y) * a;
        ccp.z += (tcp.z - ccp.z) * a;
    }
    @Override
    public void render(GuiGraphics gg, int mx, int my, float ptick) {
        interpolateCamera();
        long now = System.currentTimeMillis();
        float dt = Math.min((now - lt) / 1000.0f, 0.1f);
        lt = now;
        ct += dt;
        this.pt += dt;
        updatePlanetPositions(dt);
        for (Planet p : ps) p.ump(dt);
        if (tm) {
            if (tmm && tmoon != null && pptm != null) updateTargetCameraMoon();
            else if (tp != null) updateTargetCameraPlanet();
        }
        updateHoverObject(mx, my);
        smz += (cz - smz) * sips;
        RenderSystem.clearColor(0, 0, 0, 1.0f);
        RenderSystem.clear(16640, true);
        float starPanX = getStarPanX() + getCameraPanX();
        float starPanY = getStarPanY() + getCameraPanY();
        RenderSystem.depthMask(false);
        RenderSystem.disableDepthTest();
        renderStars(gg, starPanX, starPanY);
        RenderSystem.clear(256, false);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        float rx3d = CameraHelper.normalizeAngle(crx);
        float ry3d = CameraHelper.normalizeAngle(cry);
        float oldx = crx, oldy = cry;
        crx = rx3d;
        cry = ry3d;
        RenderSystem.depthFunc(515);
        RenderSystem.enableCull();
        PoseStack pose = gg.pose();
        pose.pushPose();
        pose.translate(this.width / 2, this.height / 2, 0);
        RenderSystem.depthMask(false);
        renderOrbits(pose);
        float oa = CameraHelper.calculateAlpha(cz, mofs, mofe);
        if (oa > 0.01f) renderMoonOrbits(pose, oa);
        RenderSystem.depthMask(true);
        for (Planet p : ps) {
            renderPlanet(pose, p, false);
            if (p.gn().contains("Сатурн")) renderSaturnRings(pose, p);
        }
        float ma = CameraHelper.calculateAlpha(cz, mfs, mfe);
        if (ma > 0.01f) {
            for (Planet p : ps) {
                for (Planet.Moon m : p.gm()) {
                    renderMoon(pose, m, p, ma);
                }
            }
        }
        renderPlanet(pose, sun, true);
        if (sun.is()) {
            RenderSystem.depthMask(false);
            renderSunGlow(pose);
            RenderSystem.depthMask(true);
        }
        RenderSystem.depthMask(false);
        for (Planet p : ps) {
            if (hp == p || sp_ == p) renderSelectionRing(pose, p.gp(), p.gs().x * 1.2f, sp_ == p);
            for (Planet.Moon m : p.gm()) {
                boolean mh = (hm == m && ppm == p);
                boolean ms_ = (sm == m && pfsm == p);
                boolean mt = (tm && tmm && tmoon == m && pptm == p);
                if (mh || ms_ || mt) {
                    float ra = ms_ ? 0.9f : (mt ? 0.8f : 0.6f);
                    float msz = p.gs().x * m.gsm();
                    renderMoonRing(pose, m.gp(), msz * 1.3f, ms_ || mt, ra);
                }
            }
        }
        RenderSystem.depthMask(true);
        pose.popPose();
        crx = oldx;
        cry = oldy;
        if (!ipnl.v) {
            if (hp != null && !ipnl.imo(mx, my)) {
                gg.drawString(mc.font, hp.gn(), mx + 8, my - 10, 0xFFFFFF, false);
            } else if (hm != null && ppm != null && !ipnl.imo(mx, my)) {
                gg.drawString(mc.font, hm.gn(), mx + 8, my - 10, 0xCCCCFF, false);
            }
        }
        super.render(gg, mx, my, ptick);
        RenderSystem.clear(256, false);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        ipnl.r(gg, pt, mc);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        RenderSystem.disableCull();
    }
    private void renderMoonRing(PoseStack pose, Vector3f wp, float r, boolean sel, float a) {
        float p = 0.5f + (float)Math.sin(pt * (sel ? 12.0f : 8.0f)) * 0.5f;
        float fa = a * (0.5f + p * 0.5f);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        int seg = 50;
        b.begin(VertexFormat.Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i <= seg; i++) {
            float ang = (float)(2 * Math.PI * i / seg);
            float x = (float)(Math.cos(ang) * r);
            float z = (float)(Math.sin(ang) * r);
            Vector3f res = applyCameraTransform(new Vector3f(x + wp.x, wp.y, z + wp.z));
            b.vertex(m, res.x, res.y, res.z).color(0.4f, 0.8f, 1.0f, fa).endVertex();
        }
        t.end();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
    private void renderMoonOrbits(PoseStack pose, float a) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        for (Planet p : ps) {
            if (p.gm().isEmpty()) continue;
            for (Planet.Moon moon : p.gm()) {
                float r = p.gs().x * moon.gror();
                int seg = 80;
                b.begin(VertexFormat.Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
                for (int i = 0; i <= seg; i++) {
                    float ang = (float)(2 * Math.PI * i / seg);
                    float x = (float)(Math.cos(ang) * r);
                    float z = (float)(Math.sin(ang) * r);
                    Vector3f wp = new Vector3f(p.gp().x + x, p.gp().y, p.gp().z + z);
                    Vector3f res = applyCameraTransform(wp);
                    b.vertex(m, res.x, res.y, res.z).color(0.5f, 0.6f, 0.9f, a * 0.4f).endVertex();
                }
                t.end();
            }
        }
        RenderSystem.disableBlend();
        RenderSystem.enableCull();
    }
    private void renderMoon(PoseStack pose, Planet.Moon m, Planet parent, float a) {
        if (a <= 0.01f) return;
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, m.gt());
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(true);
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f mat = pose.last().pose();
        b.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
        Vector3f wp = m.gp();
        float msz = parent.gs().x * m.gsm();
        Vector3f sz = new Vector3f(msz, msz, msz);
        Vector3f[] norms = RenderHelper.getFaceNormals();
        Vector3f[] verts = {
                new Vector3f(-sz.x/2, -sz.y/2, -sz.z/2), new Vector3f( sz.x/2, -sz.y/2, -sz.z/2),
                new Vector3f( sz.x/2,  sz.y/2, -sz.z/2), new Vector3f(-sz.x/2,  sz.y/2, -sz.z/2),
                new Vector3f(-sz.x/2, -sz.y/2,  sz.z/2), new Vector3f( sz.x/2, -sz.y/2,  sz.z/2),
                new Vector3f( sz.x/2,  sz.y/2,  sz.z/2), new Vector3f(-sz.x/2,  sz.y/2,  sz.z/2)
        };
        int[][] fv = {{3,7,6,3,6,2}, {0,1,5,0,5,4}, {0,4,7,0,7,3}, {4,5,6,4,6,7}, {1,2,6,1,6,5}, {0,3,2,0,2,1}};
        float[][] uv = m.guv();
        if (uv == null) return;
        float[] fl = new float[6];
        for (int f = 0; f < 6; f++) {
            Vector3f wn = new Vector3f(norms[f]);
            float rad = (float) Math.toRadians(m.gsr());
            float c = (float) Math.cos(rad), s_ = (float) Math.sin(rad);
            float rx = wn.x * c - wn.z * s_;
            float rz = wn.x * s_ + wn.z * c;
            wn = new Vector3f(rx, wn.y, rz);
            fl[f] = RenderHelper.calculateLightLevel(wn, wp, sun.gp(), false);
        }
        for (int f = 0; f < 6; f++) {
            float in = fl[f];
            for (int i = 0; i < 6; i++) {
                int vi = fv[f][i];
                Vector3f v = verts[vi];
                float rad = (float) Math.toRadians(m.gsr());
                float c = (float) Math.cos(rad), s_ = (float) Math.sin(rad);
                float rx = v.x * c - v.z * s_;
                float rz = v.x * s_ + v.z * c;
                Vector3f res = applyCameraTransform(new Vector3f(rx + wp.x, v.y + wp.y, rz + wp.z));
                float u = uv[f][i * 2];
                float vv = uv[f][i * 2 + 1];
                b.vertex(mat, res.x, res.y, res.z).uv(u, vv).color(in, in, in, a).endVertex();
            }
        }
        t.end();
        RenderSystem.disableBlend();
    }
    private void renderSelectionRing(PoseStack pose, Vector3f wp, float r, boolean sel) {
        float p = 0.5f + (float)Math.sin(pt * (sel ? 12.0f : 8.0f)) * 0.5f;
        float a = (sel ? 0.9f : 0.6f) * (0.5f + p * 0.5f);
        float rd = sel ? 0.6f : 0.4f;
        float gd = sel ? 0.9f : 0.7f;
        float bd = 1.0f;
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        int seg = 60;
        b.begin(VertexFormat.Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i <= seg; i++) {
            float ang = (float)(2 * Math.PI * i / seg);
            float x = (float)(Math.cos(ang) * r);
            float z = (float)(Math.sin(ang) * r);
            Vector3f res = applyCameraTransform(new Vector3f(x + wp.x, wp.y, z + wp.z));
            b.vertex(m, res.x, res.y, res.z).color(rd, gd, bd, a).endVertex();
        }
        t.end();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
    private boolean isMouseOverObjectExact(Vector3f objectPos, float objectSize, int mx, int my) {
        float halfSize = objectSize / 2;
        Vector3f[] corners = {
                new Vector3f(objectPos.x - halfSize, objectPos.y - halfSize, objectPos.z - halfSize),
                new Vector3f(objectPos.x + halfSize, objectPos.y - halfSize, objectPos.z - halfSize),
                new Vector3f(objectPos.x + halfSize, objectPos.y + halfSize, objectPos.z - halfSize),
                new Vector3f(objectPos.x - halfSize, objectPos.y + halfSize, objectPos.z - halfSize),
                new Vector3f(objectPos.x - halfSize, objectPos.y - halfSize, objectPos.z + halfSize),
                new Vector3f(objectPos.x + halfSize, objectPos.y - halfSize, objectPos.z + halfSize),
                new Vector3f(objectPos.x + halfSize, objectPos.y + halfSize, objectPos.z + halfSize),
                new Vector3f(objectPos.x - halfSize, objectPos.y + halfSize, objectPos.z + halfSize)
        };
        float scx = this.width / 2;
        float scy = this.height / 2;
        float minX = Float.MAX_VALUE, minY = Float.MAX_VALUE;
        float maxX = Float.MIN_VALUE, maxY = Float.MIN_VALUE;
        for (Vector3f corner : corners) {
            Vector3f screenPos = applyCameraTransform(corner);
            float x = scx + screenPos.x;
            float y = scy + screenPos.y;
            minX = Math.min(minX, x);
            minY = Math.min(minY, y);
            maxX = Math.max(maxX, x);
            maxY = Math.max(maxY, y);
        }
        return mx >= minX && mx <= maxX && my >= minY && my <= maxY;
    }
    private void updateHoverObject(int mx, int my) {
        if (ipnl.imo(mx, my)) {
            hp = null;
            hm = null;
            ppm = null;
            return;
        }
        if (Math.abs(cz - lastCz) > 0.5f) {
            hp = null;
            hm = null;
            ppm = null;
            lastCz = cz;
            return;
        }
        lastCz = cz;
        List<HoverObject> hitObjects = new ArrayList<>();
        float ma = CameraHelper.calculateAlpha(cz, mfs, mfe);
        if (ma > 0.1f) {
            for (Planet p : ps) {
                for (Planet.Moon m : p.gm()) {
                    float msz = p.gs().x * m.gsm();
                    if (isMouseOverObjectExact(m.gp(), msz, mx, my)) {
                        float dist = calculateDistanceToCamera(m.gp());
                        hitObjects.add(new HoverObject(m, p, dist));
                    }
                }
            }
        }
        for (Planet p : ps) {
            if (isMouseOverObjectExact(p.gp(), p.gs().x, mx, my)) {
                float dist = calculateDistanceToCamera(p.gp());
                hitObjects.add(new HoverObject(p, dist));
            }
        }
        HoverObject closest = null;
        float minDist = Float.MAX_VALUE;
        for (HoverObject obj : hitObjects) {
            if (obj.distanceToCamera < minDist) {
                minDist = obj.distanceToCamera;
                closest = obj;
            }
        }
        if (closest != null) {
            if (closest.type == HoverObject.Type.PLANET) {
                hp = closest.planet;
                hm = null;
                ppm = null;
            } else {
                hm = closest.moon;
                ppm = closest.parentPlanet;
                hp = null;
            }
        } else {
            hp = null;
            hm = null;
            ppm = null;
        }
    }
    private void renderSunGlow(PoseStack pose) {
        if (!sun.is()) return;
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        float gp = 0.8f + (float)Math.sin(pt * 2.0f) * 0.2f;
        Vector3f wp = sun.gp();
        Vector3f ss = sun.gs();
        Planet.GlowLayer[] gl = sun.ggl();
        for (int i = gl.length - 1; i >= 0; i--) {
            Planet.GlowLayer l = gl[i];
            float sx = ss.x * l.sm, sy = ss.y * l.sm, sz = ss.z * l.sm;
            Vector3f[] verts = {
                    new Vector3f(-sx/2, -sy/2, -sz/2), new Vector3f( sx/2, -sy/2, -sz/2),
                    new Vector3f( sx/2,  sy/2, -sz/2), new Vector3f(-sx/2,  sy/2, -sz/2),
                    new Vector3f(-sx/2, -sy/2,  sz/2), new Vector3f( sx/2, -sy/2,  sz/2),
                    new Vector3f( sx/2,  sy/2,  sz/2), new Vector3f(-sx/2,  sy/2,  sz/2)
            };
            int[][] faces = {{0,1,2,0,2,3}, {4,6,5,4,7,6}, {0,4,5,0,5,1}, {2,6,7,2,7,3}, {0,3,7,0,7,4}, {1,5,6,1,6,2}};
            b.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
            float fa = l.a * gp;
            for (int[] face : faces) {
                for (int vi : face) {
                    Vector3f vert = verts[vi];
                    Vector3f res = applyCameraTransform(new Vector3f(vert.x + wp.x, vert.y + wp.y, vert.z + wp.z));
                    b.vertex(m, res.x, res.y, res.z).color(l.r, l.g, l.b, fa).endVertex();
                }
            }
            t.end();
        }
        RenderSystem.disableBlend();
    }
    private void updateTargetCameraPlanet() {
        if (tp == null) return;
        Vector3f pp = tp.gp();
        tcp.x = pp.x + toff.x;
        tcp.y = pp.y + toff.y;
        tcp.z = pp.z + toff.z;
        trx = trx_t;
        try_ = try_t;
        tz = tz_t;
    }
    private void updateTargetCameraMoon() {
        if (tmoon == null || pptm == null) return;
        Vector3f mp = tmoon.gp();
        tcp.x = mp.x + toff.x;
        tcp.y = mp.y + toff.y;
        tcp.z = mp.z + toff.z;
        trx = trx_t;
        try_ = try_t;
        tz = tz_t;
    }
    private void setTargetPlanet(Planet p) {
        if (p == null) return;
        tm = true;
        tmm = false;
        tp = p;
        tmoon = null;
        pptm = null;
        trx_t = trx;
        try_t = try_;
        tz_t = tz;
        toff.x = tcp.x - p.gp().x;
        toff.y = tcp.y - p.gp().y;
        toff.z = tcp.z - p.gp().z;
    }
    private void setTargetMoon(Planet.Moon m, Planet parent) {
        if (m == null || parent == null) return;
        tm = true;
        tmm = true;
        tmoon = m;
        tp = null;
        pptm = parent;
        trx_t = trx;
        try_t = try_;
        tz_t = 80.0f;
        toff.x = tcp.x - m.gp().x;
        toff.y = tcp.y - m.gp().y;
        toff.z = tcp.z - m.gp().z;
    }

    private void stopTracking() {
        tm = false;
        tmm = false;
        tp = null;
        tmoon = null;
        pptm = null;
    }

    private void toggleTracking() {
        if (tm) {
            stopTracking();
        } else if (sm != null && pfsm != null) {
            setTargetMoon(sm, pfsm);
        } else if (sp_ != null) {
            setTargetPlanet(sp_);
        }
    }

    private void centerOnPlanet(Planet p) {
        if (p == null) return;
        tcp = new Vector3f(p.gp());
        trx = 30.0f;
        try_ = 45.0f;
        tz = 60.0f;
        crx_c = 30.0f;
        cry_c = 45.0f;
        if (tm) stopTracking();
    }

    private void centerOnMoon(Planet.Moon m, Planet parent) {
        if (m == null) return;
        tcp = new Vector3f(m.gp());
        trx = 30.0f;
        try_ = 45.0f;
        tz = 80.0f;
        crx_c = 30.0f;
        cry_c = 45.0f;
        if (tm) stopTracking();
    }

    private float getScrollSpeed() {
        float lz = (float)(Math.log(cz / 50.0f) / Math.log(2.0f));
        return Math.min(1.5f, Math.max(0.3f, (float)Math.pow(0.85f, Math.abs(lz))));
    }

    private Vector3f getCameraRight() {
        float ry = (float) Math.toRadians(CameraHelper.normalizeAngle(cry));
        return new Vector3f((float) Math.cos(ry), 0, (float) Math.sin(ry)).normalize();
    }

    private Vector3f getCameraUp() {
        float rx = (float) Math.toRadians(CameraHelper.normalizeAngle(crx));
        float ry = (float) Math.toRadians(CameraHelper.normalizeAngle(cry));
        return new Vector3f((float)(-Math.sin(ry) * Math.sin(rx)), (float) Math.cos(rx), (float)(-Math.cos(ry) * Math.sin(rx))).normalize();
    }

    private float calculateDistanceToCamera(Vector3f wp) {
        float x = wp.x - ccp.x, y = wp.y - ccp.y, z = wp.z - ccp.z;
        float rx = (float) Math.toRadians(CameraHelper.normalizeAngle(crx));
        float ry = (float) Math.toRadians(CameraHelper.normalizeAngle(cry));
        float cx = (float) Math.cos(rx), sx = (float) Math.sin(rx);
        float cy = (float) Math.cos(ry), sy = (float) Math.sin(ry);
        float x1 = x * cy + z * sy;
        float z1 = -x * sy + z * cy;
        float y1 = y;
        float y2 = y1 * cx - z1 * sx;
        float z2 = y1 * sx + z1 * cx;
        return Math.abs(z2);
    }
    private Vector3f applyCameraTransform(Vector3f wp) {
        float x = wp.x - ccp.x, y = wp.y - ccp.y, z = wp.z - ccp.z;
        float rx = (float) Math.toRadians(CameraHelper.normalizeAngle(crx));
        float ry = (float) Math.toRadians(CameraHelper.normalizeAngle(cry));
        float cx = (float) Math.cos(rx), sx = (float) Math.sin(rx);
        float cy = (float) Math.cos(ry), sy = (float) Math.sin(ry);
        float x1 = x * cy + z * sy;
        float z1 = -x * sy + z * cy;
        float y1 = y;
        float y2 = y1 * cx - z1 * sx;
        float z2 = y1 * sx + z1 * cx;
        float zf = cz;
        return new Vector3f(x1 * zf, y2 * zf, -z2);
    }
    private void updatePlanetPositions(float dt) {
        for (Planet p : ps) {
            float ang = (float) Math.toRadians(p.gos() * ct);
            float rad = p.gor();
            float tilt = p.got();
            float x = (float)(Math.cos(ang) * rad);
            float z = (float)(Math.sin(ang) * rad);
            float y = (float)(Math.sin(ang) * tilt);
            p.sp(new Vector3f(x, y, z));
            p.asr(dt * 360.0f / p.grp() * 0.2f);
        }
    }
    private void renderPlanet(PoseStack pose, Planet p, boolean isSun) {
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, p.gt());
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(true);
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        b.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
        Vector3f wp = p.gp();
        Vector3f[] norms = RenderHelper.getFaceNormals();
        Vector3f[] verts = {
                new Vector3f(-p.gs().x/2, -p.gs().y/2, -p.gs().z/2), new Vector3f( p.gs().x/2, -p.gs().y/2, -p.gs().z/2),
                new Vector3f( p.gs().x/2,  p.gs().y/2, -p.gs().z/2), new Vector3f(-p.gs().x/2,  p.gs().y/2, -p.gs().z/2),
                new Vector3f(-p.gs().x/2, -p.gs().y/2,  p.gs().z/2), new Vector3f( p.gs().x/2, -p.gs().y/2,  p.gs().z/2),
                new Vector3f( p.gs().x/2,  p.gs().y/2,  p.gs().z/2), new Vector3f(-p.gs().x/2,  p.gs().y/2,  p.gs().z/2)
        };
        int[][] fv = {{3,7,6,3,6,2}, {0,1,5,0,5,4}, {0,4,7,0,7,3}, {4,5,6,4,6,7}, {1,2,6,1,6,5}, {0,3,2,0,2,1}};
        float[][] uv = p.guv();
        float[] fl = new float[6];
        for (int f = 0; f < 6; f++) {
            Vector3f wn = new Vector3f(norms[f]);
            if (!isSun) {
                float rad = (float) Math.toRadians(p.gsr());
                float c = (float) Math.cos(rad), s_ = (float) Math.sin(rad);
                float rx = wn.x * c - wn.z * s_;
                float rz = wn.x * s_ + wn.z * c;
                wn = new Vector3f(rx, wn.y, rz);
            }
            fl[f] = RenderHelper.calculateLightLevel(wn, wp, sun.gp(), isSun);
        }
        float spulse = isSun ? RenderHelper.getSunPulse(pt) : 1.0f;
        for (int f = 0; f < 6; f++) {
            float in = isSun ? spulse : fl[f];
            for (int i = 0; i < 6; i++) {
                int vi = fv[f][i];
                Vector3f vert = verts[vi];
                float rx, ry, rz;
                if (!isSun) {
                    float rad = (float) Math.toRadians(p.gsr());
                    float c = (float) Math.cos(rad), s_ = (float) Math.sin(rad);
                    rx = vert.x * c - vert.z * s_;
                    rz = vert.x * s_ + vert.z * c;
                    ry = vert.y;
                } else {
                    float rad = (float) Math.toRadians(pt * 15.0f);
                    float c = (float) Math.cos(rad), s_ = (float) Math.sin(rad);
                    rx = vert.x * c - vert.z * s_;
                    rz = vert.x * s_ + vert.z * c;
                    ry = vert.y;
                }
                Vector3f res = applyCameraTransform(new Vector3f(rx + wp.x, ry + wp.y, rz + wp.z));
                float u = uv[f][i * 2], v = uv[f][i * 2 + 1];
                if (isSun) {
                    b.vertex(m, res.x, res.y, res.z).uv(u, v).color(in, in * 0.85f, in * 0.6f, 1.0f).endVertex();
                } else {
                    b.vertex(m, res.x, res.y, res.z).uv(u, v).color(in, in, in, 1.0f).endVertex();
                }
            }
        }
        t.end();
    }

    private void renderOrbits(PoseStack pose) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        for (Planet p : ps) {
            float rad = p.gor(), tilt = p.got();
            int seg = 150;
            b.begin(VertexFormat.Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            for (int i = 0; i <= seg; i++) {
                float ang = (float)(2 * Math.PI * i / seg);
                float x = (float)(Math.cos(ang) * rad);
                float z = (float)(Math.sin(ang) * rad);
                float y = (float)(Math.sin(ang) * tilt);
                Vector3f res = applyCameraTransform(new Vector3f(x, y, z));
                b.vertex(m, res.x, res.y, res.z).color(0.4f, 0.5f, 0.8f, 0.4f).endVertex();
            }
            t.end();
        }
        RenderSystem.disableBlend();
        RenderSystem.enableCull();
    }
    private void renderSaturnRings(PoseStack pose, Planet saturn) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        Tesselator t = Tesselator.getInstance();
        BufferBuilder b = t.getBuilder();
        Matrix4f m = pose.last().pose();
        Vector3f sp = applyCameraTransform(saturn.gp());
        int seg = 80;
        float or = 1.8f;
        b.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i <= seg; i++) {
            float ang = (float)(2 * Math.PI * i / seg);
            float x = (float)(Math.cos(ang) * or);
            float z = (float)(Math.sin(ang) * or);
            b.vertex(m, sp.x + x, sp.y, sp.z + z).color(0.8f, 0.7f, 0.4f, 0.35f).endVertex();
        }
        t.end();
        RenderSystem.disableBlend();
    }
    @Override
    public boolean mouseScrolled(double mx, double my, double d) {
        if (ipnl.imo((int)mx, (int)my)) {
            ipnl.sc((int)d);
            return true;
        }
        float zd = (float)d * zs;
        float nz = tz * (1.0f + zd);
        tz = Math.min(maxz, Math.max(minz, nz));
        if (tm) tz_t = tz;
        return true;
    }
    @Override
    public boolean keyPressed(int kc, int sc, int mod) {
        if (kc == 46) {
            toggleTracking();
            return true;
        }
        if (kc == 256 && tm) {
            stopTracking();
            return true;
        }
        if (kc == 32) {
            resetCamera();
            return true;
        }
        if (kc == 256 && ipnl.v) {
            ipnl.v = false;
            return true;
        }
        return super.keyPressed(kc, sc, mod);
    }
    private void resetCamera() {
        trx = 30.0f;
        try_ = 45.0f;
        crx = 30.0f;
        cry = 45.0f;
        crx_c = 30.0f;
        cry_c = 45.0f;
        tz = 50.0f;
        tcp.set(0, 0, 0);
        if (tm) stopTracking();
    }
    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        int imx = (int)mx, imy = (int)my;
        if (ipnl.v) {
            if (ipnl.ioc(imx, imy)) {
                ipnl.v = false;
                return true;
            }
            if (ipnl.iot(imx, imy)) {
                ipnl.sd(imx, imy);
                return true;
            }
            if (!ipnl.imo(imx, imy)) ipnl.v = false;
        }
        if (btn == 0) {
            if (hm != null && ppm != null) {
                if (tm) stopTracking();
                sm = hm;
                sp_ = null;
                pfsm = ppm;
                ipnl.setObj(hm.gn(), MoonDescriptionProvider.getMoonDescription(hm, ppm));
                return true;
            } else if (hp != null) {
                if (tm && tp != hp) stopTracking();
                sp_ = hp;
                sm = null;
                pfsm = null;
                ipnl.setObj(hp.gn(), PlanetDescriptionProvider.getPlanetDescription(hp));
                return true;
            } else if (!tm) {
                if (!ipnl.imo(imx, imy)) {
                    sp_ = null;
                    sm = null;
                    pfsm = null;
                }
            }
        }
        if (btn == 1) {
            if (sp_ != null) {
                if (tm) setTargetPlanet(sp_);
                else centerOnPlanet(sp_);
                return true;
            } else if (sm != null && pfsm != null) {
                if (tm) setTargetMoon(sm, pfsm);
                else centerOnMoon(sm, pfsm);
                return true;
            }
        }
        if (btn == 2) {
            if (tm && hasShiftDown()) stopTracking();
            id = !hasShiftDown();
            ip = hasShiftDown();
            lmx = (float)mx;
            lmy = (float)my;
            return true;
        }
        return super.mouseClicked(mx, my, btn);
    }

    @Override
    public boolean mouseReleased(double mx, double my, int btn) {
        if (btn == 2) {
            id = false;
            ip = false;
        }
        ipnl.st();
        return super.mouseReleased(mx, my, btn);
    }

    @Override
    public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
        int imx = (int)mx, imy = (int)my;
        if (ipnl.id && btn == 0) {
            ipnl.dg(imx, imy);
            return true;
        }
        if (btn == 2) {
            float delx = (float)mx - lmx, dely = (float)my - lmy;
            float sc = getScrollSpeed();
            if (ip) {
                if (tm) stopTracking();
                float psc = bps * sc * 0.02f;
                Vector3f r = getCameraRight();
                Vector3f u = getCameraUp();
                tcp.x += (-delx * r.x - dely * u.x) * psc;
                tcp.y += -dely * u.y * psc;
                tcp.z += (-delx * r.z - dely * u.z) * psc;
            } else if (id) {
                try_ += delx * brs * sc * 0.5f;
                trx += dely * brs * sc * 0.5f;
                if (tm) {
                    trx_t = trx;
                    try_t = try_;
                }
            }
            lmx = (float)mx;
            lmy = (float)my;
            return true;
        }
        return super.mouseDragged(mx, my, btn, dx, dy);
    }
    @Override
    public boolean isPauseScreen() {
        return false;
    }
}