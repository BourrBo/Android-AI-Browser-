package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p96 {
    public static final gm2 g = hq2.D(new qc5((byte) 18), new so5(6));
    public final di4 a;
    public final di4 b = new di4(0.0f);
    public final ei4 c = new ei4(0);
    public c15 d = c15.e;
    public long e = zb6.b;
    public final hi4 f;

    public p96(c74 c74Var, float f) {
        this.a = new di4(f);
        this.f = new hi4(c74Var, hq3.q);
    }

    public final void a(c74 c74Var, c15 c15Var, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.h(f2);
        float f3 = c15Var.a;
        float f4 = c15Var.b;
        c15 c15Var2 = this.d;
        float f5 = c15Var2.a;
        di4 di4Var = this.a;
        if (f3 != f5 || f4 != c15Var2.b) {
            boolean z = c74Var == c74.k;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? c15Var.d : c15Var.c;
            float fG = di4Var.g();
            float f7 = i;
            float f8 = fG + f7;
            if (f6 <= f8 && (f3 >= fG || f6 - f3 <= f7)) {
                f = (f3 >= fG || f6 - f3 > f7) ? 0.0f : f3 - fG;
            } else {
                f = f6 - f8;
            }
            di4Var.h(di4Var.g() + f);
            this.d = c15Var;
        }
        di4Var.h(et2.n(di4Var.g(), 0.0f, f2));
        this.c.h(i);
    }
}
