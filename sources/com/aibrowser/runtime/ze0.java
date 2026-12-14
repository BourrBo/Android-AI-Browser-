package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ze0 {
    public static final ue4 a;
    public static final ue4 b;
    public static final float c;
    public static final float d;

    static {
        float f = t60.V;
        float f2 = t60.W;
        a = new ue4(f, 8.0f, f2, 8.0f);
        if (!(f2 >= 0.0f)) {
            pl2.a("Padding must be non-negative");
        }
        b = new ue4(12.0f, 8.0f, 12.0f, 8.0f);
        if (!((8.0f >= 0.0f) & (8.0f >= 0.0f))) {
            pl2.a("Padding must be non-negative");
        }
        c = 58.0f;
        d = 40.0f;
    }
}
