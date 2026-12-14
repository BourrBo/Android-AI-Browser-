package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uw6 {
    public static final et3 a;
    public static final sw6[] b;

    static {
        et3 et3Var = new et3(8);
        sw6.a.getClass();
        tw6 tw6Var = rw6.g;
        et3Var.h(1, tw6Var);
        tw6 tw6Var2 = rw6.f;
        et3Var.h(2, tw6Var2);
        tw6 tw6Var3 = rw6.b;
        et3Var.h(4, tw6Var3);
        tw6 tw6Var4 = rw6.d;
        et3Var.h(8, tw6Var4);
        tw6 tw6Var5 = rw6.h;
        et3Var.h(16, tw6Var5);
        tw6 tw6Var6 = rw6.e;
        et3Var.h(32, tw6Var6);
        tw6 tw6Var7 = rw6.i;
        et3Var.h(64, tw6Var7);
        tw6 tw6Var8 = rw6.c;
        et3Var.h(128, tw6Var8);
        a = et3Var;
        b = new sw6[]{tw6Var, tw6Var2, tw6Var3, tw6Var7, tw6Var5, tw6Var6, tw6Var4, rw6.j, tw6Var8};
    }

    public static final void a(ej3 ej3Var, bm2 bm2Var, long j, int i, int i2) {
        if (ip2.n(j, -1L)) {
            return;
        }
        ej3Var.b(bm2Var.b, (int) ((j >>> 48) & 65535));
        ej3Var.b(bm2Var.c, (int) ((j >>> 32) & 65535));
        ej3Var.b(bm2Var.d, i - ((int) ((j >>> 16) & 65535)));
        ej3Var.b(bm2Var.e, i2 - ((int) (j & 65535)));
    }
}
