package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ht7 {
    public static final c15 a = new c15(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static hj2 b;

    public static final boolean a(long j, c15 c15Var) {
        float f = c15Var.a;
        float f2 = c15Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = c15Var.b;
        float f4 = c15Var.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    public static final long b(rl5 rl5Var, long j, pk5 pk5Var) {
        o53 o53VarC;
        long jD;
        long j2;
        hs3 hs3Var;
        int iD;
        float fN;
        hs3 hs3Var2;
        int iD2;
        hs3 hs3Var3;
        int iD3;
        float fB;
        hs3 hs3Var4;
        int iD4;
        qs3 qs3VarD = rl5Var.d(pk5Var);
        if (qs3VarD == null) {
            return 9205357640488583168L;
        }
        al5 al5Var = qs3VarD.c;
        o53 o53Var = rl5Var.v;
        if (o53Var == null || (o53VarC = qs3VarD.c()) == null) {
            return 9205357640488583168L;
        }
        int i = pk5Var.b;
        pb6 pb6Var = (pb6) al5Var.a();
        if (i > (pb6Var == null ? 0 : qs3VarD.b(pb6Var))) {
            return 9205357640488583168L;
        }
        c34 c34Var = (c34) rl5Var.A.getValue();
        c34Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (o53VarC.T(o53Var, c34Var.a) >> 32));
        pb6 pb6Var2 = (pb6) al5Var.a();
        if (pb6Var2 == null) {
            jD = zb6.b;
        } else {
            hs3 hs3Var5 = pb6Var2.b;
            int iB = qs3VarD.b(pb6Var2);
            if (iB < 1) {
                jD = zb6.b;
            } else {
                int iD5 = hs3Var5.d(et2.o(i, 0, iB - 1));
                jD = fo2.d(pb6Var2.h(iD5), hs3Var5.c(iD5, true));
            }
        }
        if (zb6.d(jD)) {
            pb6 pb6Var3 = (pb6) al5Var.a();
            fN = (pb6Var3 != null && (iD4 = (hs3Var4 = pb6Var3.b).d(i)) < hs3Var4.f) ? pb6Var3.f(iD4) : -1.0f;
            j2 = 4294967295L;
        } else {
            j2 = 4294967295L;
            int i2 = (int) (jD >> 32);
            pb6 pb6Var4 = (pb6) al5Var.a();
            float f = (pb6Var4 != null && (iD2 = (hs3Var2 = pb6Var4.b).d(i2)) < hs3Var2.f) ? pb6Var4.f(iD2) : -1.0f;
            int i3 = ((int) (jD & 4294967295L)) - 1;
            pb6 pb6Var5 = (pb6) al5Var.a();
            float fG = (pb6Var5 != null && (iD = (hs3Var = pb6Var5.b).d(i3)) < hs3Var.f) ? pb6Var5.g(iD) : -1.0f;
            fN = et2.n(fIntBitsToFloat, Math.min(f, fG), Math.max(f, fG));
        }
        if (fN == -1.0f) {
            return 9205357640488583168L;
        }
        if (!eo2.a(j, 0L) && Math.abs(fIntBitsToFloat - fN) > ((int) (j >> 32)) / 2) {
            return 9205357640488583168L;
        }
        pb6 pb6Var6 = (pb6) al5Var.a();
        if (pb6Var6 != null && (iD3 = (hs3Var3 = pb6Var6.b).d(i)) < hs3Var3.f) {
            float f2 = hs3Var3.f(iD3);
            fB = ((hs3Var3.b(iD3) - f2) / 2.0f) + f2;
        } else {
            fB = -1.0f;
        }
        if (fB == -1.0f) {
            return 9205357640488583168L;
        }
        return o53Var.T(o53VarC, (((long) Float.floatToRawIntBits(fN)) << 32) | (((long) Float.floatToRawIntBits(fB)) & j2));
    }

    public static final hj2 c() {
        hj2 hj2Var = b;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(15.5f, 14.0f);
        zvVar.f(-0.79f);
        zvVar.h(-0.28f, -0.27f);
        zvVar.c(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        zvVar.c(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        zvVar.j(3.0f, 5.91f, 3.0f, 9.5f);
        zvVar.j(5.91f, 16.0f, 9.5f, 16.0f);
        zvVar.d(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        zvVar.h(0.27f, 0.28f);
        zvVar.m(0.79f);
        zvVar.h(5.0f, 4.99f);
        zvVar.g(20.49f, 19.0f);
        zvVar.h(-4.99f, -5.0f);
        zvVar.b();
        zvVar.i(9.5f, 14.0f);
        zvVar.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        zvVar.j(7.01f, 5.0f, 9.5f, 5.0f);
        zvVar.j(14.0f, 7.01f, 14.0f, 9.5f);
        zvVar.j(11.99f, 14.0f, 9.5f, 14.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        b = hj2VarB;
        return hj2VarB;
    }

    public static final c15 d(o53 o53Var) {
        c15 c15VarH = fo2.h(o53Var, true);
        long jH = o53Var.H(c15VarH.f());
        float f = c15VarH.c;
        float f2 = c15VarH.d;
        long jH2 = o53Var.H((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        return new c15(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH & 4294967295L)), Float.intBitsToFloat((int) (jH2 >> 32)), Float.intBitsToFloat((int) (jH2 & 4294967295L)));
    }
}
