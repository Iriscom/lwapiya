package iris.com.lwapiya.glavnoe;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.List;

public class InfoPanel {
    public boolean v = false;
    public String t = "";
    public List<String> d = new ArrayList<>();
    public int x = 10, y = 10, w = 220, h = 150;
    public boolean id = false;
    public int dox = 0, doy = 0;
    public int so = 0;
    public int ms = 0;
    public int lh = 10;
    public void setObj(String t, String dt) {
        this.t = t;
        d.clear();
        String[] wds = dt.split(" ");
        StringBuilder l = new StringBuilder();
        for (String w : wds) {
            if (l.length() + w.length() + 1 <= 35) {
                if (l.length() > 0) l.append(" ");
                l.append(w);
            } else {
                d.add(l.toString());
                l = new StringBuilder(w);
            }
        }
        if (l.length() > 0) d.add(l.toString());
        v = true;
        so = 0;
        upms();
    }
    public void upms() {
        int ch = d.size() * lh + 25;
        ms = Math.max(0, ch - h + 35);
    }
    public void sc(int delta) {
        so = Math.max(0, Math.min(ms, so - delta * 15));
    }
    public void sd(int mx, int my) {
        id = true;
        dox = x - mx;
        doy = y - my;
    }
    public void dg(int mx, int my) {
        if (id) {
            x = mx + dox;
            y = my + doy;
            x = Math.max(0, Math.min(x, 400));
            y = Math.max(0, Math.min(y, 250));
        }
    }
    public void st() {
        id = false;
    }
    public void r(GuiGraphics gg, float pt, Minecraft mc) {
        if (!v) return;
        gg.fill(x + 2, y + 2, x + w + 2, y + h + 2, 0x44000000);
        gg.fill(x, y, x + w, y + h, 0xDD111111);
        gg.fill(x, y, x + w, y + 1, 0xFF66CCFF);
        gg.fill(x, y + h - 1, x + w, y + h, 0xFF66CCFF);
        gg.fill(x, y, x + 1, y + h, 0xFF66CCFF);
        gg.fill(x + w - 1, y, x + w, y + h, 0xFF66CCFF);
        gg.fill(x + 2, y + 2, x + w - 2, y + 24, 0xCC3388CC);
        gg.drawString(mc.font, "★", x + 6, y + 6, 0xFFDDBB44, false);
        gg.drawString(mc.font, t, x + 18, y + 7, 0xFFFFFF, false);
        gg.fill(x + w - 16, y + 4, x + w - 4, y + 16, 0xCCFF5555);
        gg.drawString(mc.font, "X", x + w - 13, y + 6, 0xFFFFFF, false);
        gg.fill(x + 4, y + 26, x + w - 4, y + 27, 0xFF557799);
        int sy = y + 32;
        int ey = y + h - 6;
        if (ms > 0) {
            int sh = Math.max(25, (h - 45) * (h - 45) / (ms + h));
            int sp = (ey - sy - sh) * so / ms;
            gg.fill(x + w - 6, sy + sp, x + w - 2, sy + sp + sh, 0xCC88AACC);
        }
        gg.enableScissor(x + 4, sy, x + w - 10, ey);
        int ly = sy - so;
        for (String l : d) {
            if (ly >= sy && ly + lh <= ey) gg.drawString(mc.font, l, x + 6, ly, 0xDDDDDD, false);
            ly += lh;
        }
        if (d.isEmpty() || ly < ey - 15) gg.drawString(mc.font, "★ ПКМ для слежения", x + 6, ey - 12, 0x88AACCFF, false);
        gg.disableScissor();
    }

    public boolean imo(int mx, int my) {
        return v && mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    public boolean ioc(int mx, int my) {
        return v && mx >= x + w - 16 && mx <= x + w - 4 && my >= y + 4 && my <= y + 16;
    }

    public boolean iot(int mx, int my) {
        return v && mx >= x + 2 && mx <= x + w - 40 && my >= y + 2 && my <= y + 24;
    }
}