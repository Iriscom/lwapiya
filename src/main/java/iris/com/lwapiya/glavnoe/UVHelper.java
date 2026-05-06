package iris.com.lwapiya.glavnoe;

public class UVHelper {
    public static float[][] generatePlanetUV() {
        float[][] uv = new float[6][12];
        float tu1 = 16f/64f, tv1 = 0f/64f, tu2 = 32f/64f, tv2 = 16f/64f;
        float bu1 = 16f/64f, bv1 = 16f/64f, bu2 = 32f/64f, bv2 = 32f/64f;
        float lu1 = 0f/64f, lv1 = 32f/64f, lu2 = 16f/64f, lv2 = 48f/64f;
        float ru1 = 16f/64f, rv1 = 32f/64f, ru2 = 32f/64f, rv2 = 48f/64f;
        float fu1 = 32f/64f, fv1 = 32f/64f, fu2 = 48f/64f, fv2 = 48f/64f;
        float bau1 = 16f/64f, bav1 = 48f/64f, bau2 = 32f/64f, bav2 = 64f/64f;
        float[][][] fuv = {{{tu1, tv1}, {tu2, tv1}, {tu2, tv2}, {tu1, tv2}},
                {{bu1, bv1}, {bu2, bv1}, {bu2, bv2}, {bu1, bv2}},
                {{lu1, lv1}, {lu2, lv1}, {lu2, lv2}, {lu1, lv2}},
                {{ru1, rv1}, {ru2, rv1}, {ru2, rv2}, {ru1, rv2}},
                {{fu1, fv1}, {fu2, fv1}, {fu2, fv2}, {fu1, fv2}},
                {{bau1, bav1}, {bau2, bav1}, {bau2, bav2}, {bau1, bav2}}};
        for (int f = 0; f < 6; f++) {
            uv[f][0] = fuv[f][0][0]; uv[f][1] = fuv[f][0][1];
            uv[f][2] = fuv[f][1][0]; uv[f][3] = fuv[f][1][1];
            uv[f][4] = fuv[f][2][0]; uv[f][5] = fuv[f][2][1];
            uv[f][6] = fuv[f][0][0]; uv[f][7] = fuv[f][0][1];
            uv[f][8] = fuv[f][2][0]; uv[f][9] = fuv[f][2][1];
            uv[f][10] = fuv[f][3][0]; uv[f][11] = fuv[f][3][1];
        }
        return uv;
    }
    public static float[][] generateMoonUV() {
        float[][] uv = new float[6][12];
        float tu1 = 16f/64f, tv1 = 0f/64f, tu2 = 32f/64f, tv2 = 16f/64f;
        float bu1 = 16f/64f, bv1 = 16f/64f, bu2 = 32f/64f, bv2 = 32f/64f;
        float lu1 = 0f/64f, lv1 = 32f/64f, lu2 = 16f/64f, lv2 = 48f/64f;
        float ru1 = 16f/64f, rv1 = 32f/64f, ru2 = 32f/64f, rv2 = 48f/64f;
        float fu1 = 32f/64f, fv1 = 32f/64f, fu2 = 48f/64f, fv2 = 48f/64f;
        float bau1 = 16f/64f, bav1 = 48f/64f, bau2 = 32f/64f, bav2 = 64f/64f;
        float[][][] fuv = {{{tu1, tv1}, {tu2, tv1}, {tu2, tv2}, {tu1, tv2}},
                {{bu1, bv1}, {bu2, bv1}, {bu2, bv2}, {bu1, bv2}},
                {{lu1, lv1}, {lu2, lv1}, {lu2, lv2}, {lu1, lv2}},
                {{ru1, rv1}, {ru2, rv1}, {ru2, rv2}, {ru1, rv2}},
                {{fu1, fv1}, {fu2, fv1}, {fu2, fv2}, {fu1, fv2}},
                {{bau1, bav1}, {bau2, bav1}, {bau2, bav2}, {bau1, bav2}}};
        for (int f = 0; f < 6; f++) {
            uv[f][0] = fuv[f][0][0]; uv[f][1] = fuv[f][0][1];
            uv[f][2] = fuv[f][1][0]; uv[f][3] = fuv[f][1][1];
            uv[f][4] = fuv[f][2][0]; uv[f][5] = fuv[f][2][1];
            uv[f][6] = fuv[f][0][0]; uv[f][7] = fuv[f][0][1];
            uv[f][8] = fuv[f][2][0]; uv[f][9] = fuv[f][2][1];
            uv[f][10] = fuv[f][3][0]; uv[f][11] = fuv[f][3][1];
        }
        return uv;
    }
}