package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class at0 {
    public static final float[] a;
    public static final float[] b;
    public static final vf6 c;
    public static final vf6 d;
    public static final a75 e;
    public static final a75 f;
    public static final a75 g;
    public static final a75 h;
    public static final a75 i;
    public static final a75 j;
    public static final a75 k;
    public static final a75 l;
    public static final a75 m;
    public static final a75 n;
    public static final a75 o;
    public static final a75 p;
    public static final a75 q;
    public static final a75 r;
    public static final z43 s;
    public static final z43 t;
    public static final a75 u;
    public static final a75 v;
    public static final a75 w;
    public static final t34 x;
    public static final xs0[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        vf6 vf6Var = new vf6(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        vf6 vf6Var2 = new vf6(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        vf6 vf6Var3 = new vf6(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = vf6Var3;
        vf6 vf6Var4 = new vf6(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = vf6Var4;
        xu6 xu6Var = pj6.D;
        a75 a75Var = new a75("sRGB IEC61966-2.1", fArr, xu6Var, vf6Var, 0);
        e = a75Var;
        a75 a75Var2 = new a75("sRGB IEC61966-2.1 (Linear)", fArr, xu6Var, 1.0d, 0.0f, 1.0f, 1);
        f = a75Var2;
        a75 a75Var3 = new a75("scRGB-nl IEC 61966-2-2:2003", fArr, xu6Var, null, new lw((byte) 8), new lw((byte) 9), -0.799f, 2.399f, vf6Var, 2);
        g = a75Var3;
        a75 a75Var4 = new a75("scRGB IEC 61966-2-2:2003", fArr, xu6Var, 1.0d, -0.5f, 7.499f, 3);
        h = a75Var4;
        a75 a75Var5 = new a75("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, xu6Var, new vf6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = a75Var5;
        a75 a75Var6 = new a75("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, xu6Var, new vf6(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = a75Var6;
        a75 a75Var7 = new a75("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new xu6(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = a75Var7;
        a75 a75Var8 = new a75("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, xu6Var, vf6Var, 7);
        l = a75Var8;
        a75 a75Var9 = new a75("NTSC (1953)", fArr2, pj6.A, new vf6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = a75Var9;
        a75 a75Var10 = new a75("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, xu6Var, new vf6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = a75Var10;
        a75 a75Var11 = new a75("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, xu6Var, 2.2d, 0.0f, 1.0f, 10);
        o = a75Var11;
        a75 a75Var12 = new a75("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, pj6.B, new vf6(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = a75Var12;
        xu6 xu6Var2 = pj6.C;
        a75 a75Var13 = new a75("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, xu6Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = a75Var13;
        a75 a75Var14 = new a75("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, xu6Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = a75Var14;
        z43 z43Var = new z43("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = z43Var;
        z43 z43Var2 = new z43("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = z43Var2;
        a75 a75Var15 = new a75("None", fArr, xu6Var, vf6Var2, 16);
        u = a75Var15;
        a75 a75Var16 = new a75("Hybrid Log Gamma encoding", fArr3, xu6Var, null, new lw((byte) 10), new lw((byte) 11), 0.0f, 1.0f, vf6Var3, 17);
        v = a75Var16;
        a75 a75Var17 = new a75("Perceptual Quantizer encoding", fArr3, xu6Var, null, new lw((byte) 12), new lw((byte) 13), 0.0f, 1.0f, vf6Var4, 18);
        w = a75Var17;
        t34 t34Var = new t34(19, 12884901890L, "Oklab");
        x = t34Var;
        y = new xs0[]{a75Var, a75Var2, a75Var3, a75Var4, a75Var5, a75Var6, a75Var7, a75Var8, a75Var9, a75Var10, a75Var11, a75Var12, a75Var13, a75Var14, z43Var, z43Var2, a75Var15, a75Var16, a75Var17, t34Var};
    }

    public static double a(vf6 vf6Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = vf6Var.b;
        double d6 = vf6Var.c;
        double d7 = vf6Var.d;
        double d8 = vf6Var.e;
        double d9 = vf6Var.f;
        double d10 = d5 * d4;
        return (vf6Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(vf6 vf6Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / vf6Var.b;
        double d5 = 1.0d / vf6Var.c;
        double d6 = 1.0d / vf6Var.d;
        double d7 = vf6Var.e;
        double d8 = vf6Var.f;
        double d9 = (d2 * d3) / (vf6Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(vf6 vf6Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = vf6Var.b;
        double d6 = vf6Var.d;
        double dPow = (Math.pow(d4, d6) * vf6Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * vf6Var.f) + vf6Var.e), vf6Var.g) * d3;
    }

    public static double d(vf6 vf6Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -vf6Var.b;
        double d6 = vf6Var.e;
        double d7 = 1.0d / vf6Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-vf6Var.f)) + vf6Var.c), 1.0d / vf6Var.d) * d3;
    }
}
