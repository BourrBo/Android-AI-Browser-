package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u88 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("AutoMirrored.Outlined.Article", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = dq6.a;
        long j = ps0.b;
        lw5 lw5Var = new lw5(j);
        zv zvVar = new zv((byte) 2);
        zvVar.i(19.0f, 5.0f);
        zvVar.m(14.0f);
        zvVar.e(5.0f);
        zvVar.l(5.0f);
        zvVar.e(19.0f);
        zvVar.i(19.0f, 3.0f);
        zvVar.e(5.0f);
        zvVar.c(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        zvVar.m(14.0f);
        zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.f(14.0f);
        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.l(5.0f);
        zvVar.c(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        zvVar.g(19.0f, 3.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        lw5 lw5Var2 = new lw5(j);
        zv zvVar2 = new zv((byte) 2);
        zvVar2.i(14.0f, 17.0f);
        zvVar2.e(7.0f);
        zvVar2.m(-2.0f);
        zvVar2.f(7.0f);
        zvVar2.l(17.0f);
        zvVar2.b();
        zvVar2.i(17.0f, 13.0f);
        zvVar2.e(7.0f);
        zvVar2.m(-2.0f);
        zvVar2.f(10.0f);
        zvVar2.l(13.0f);
        zvVar2.b();
        zvVar2.i(17.0f, 9.0f);
        zvVar2.e(7.0f);
        zvVar2.l(7.0f);
        zvVar2.f(10.0f);
        zvVar2.l(9.0f);
        zvVar2.b();
        gj2.a(gj2Var, zvVar2.a, lw5Var2);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static long b(long j, go2 go2Var, fm5 fm5Var) {
        long jD;
        int i = zb6.c;
        long jA = go2Var.a((int) (j >> 32), true);
        long jA2 = zb6.d(j) ? jA : go2Var.a((int) (j & 4294967295L), true);
        wu6 wu6Var = null;
        wu6 wu6Var2 = fm5Var != null ? fm5Var.a : null;
        if (zb6.d(j)) {
            wu6Var = wu6Var2;
        } else if (fm5Var != null) {
            wu6Var = fm5Var.b;
        }
        if (wu6Var2 != null && !zb6.d(jA)) {
            int iOrdinal = wu6Var2.ordinal();
            if (iOrdinal == 0) {
                int i2 = (int) (jA >> 32);
                jA = fo2.d(i2, i2);
            } else {
                if (iOrdinal != 1) {
                    bv1.p();
                    return 0L;
                }
                int i3 = (int) (jA & 4294967295L);
                jA = fo2.d(i3, i3);
            }
        }
        if (wu6Var != null && !zb6.d(jA2)) {
            int iOrdinal2 = wu6Var.ordinal();
            if (iOrdinal2 == 0) {
                int i4 = (int) (jA2 >> 32);
                jD = fo2.d(i4, i4);
            } else {
                if (iOrdinal2 != 1) {
                    bv1.p();
                    return 0L;
                }
                int i5 = (int) (jA2 & 4294967295L);
                jD = fo2.d(i5, i5);
            }
            jA2 = jD;
        }
        int iMin = Math.min(zb6.g(jA), zb6.g(jA2));
        int iMax = Math.max(zb6.f(jA), zb6.f(jA2));
        return zb6.h(j) ? fo2.d(iMax, iMin) : fo2.d(iMin, iMax);
    }
}
