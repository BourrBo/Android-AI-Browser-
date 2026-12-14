package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dh4 {
    public zg k;
    public boolean l;
    public g50 m;
    public float n = 1.0f;
    public p53 o = p53.k;

    public boolean a(float f) {
        return false;
    }

    public boolean b(g50 g50Var) {
        return false;
    }

    public final void g(k63 k63Var, long j, float f, g50 g50Var) {
        rl0 rl0Var = k63Var.k;
        if (this.n != f) {
            if (!a(f)) {
                zg zgVarK = this.k;
                if (f == 1.0f) {
                    if (zgVarK != null) {
                        zgVarK.e(f);
                    }
                    this.l = false;
                } else {
                    if (zgVarK == null) {
                        zgVarK = pj6.K();
                        this.k = zgVarK;
                    }
                    zgVarK.e(f);
                    this.l = true;
                }
            }
            this.n = f;
        }
        if (!qp2.o(this.m, g50Var)) {
            if (!b(g50Var)) {
                zg zgVarK2 = this.k;
                if (g50Var == null) {
                    if (zgVarK2 != null) {
                        zgVarK2.h(null);
                    }
                    this.l = false;
                } else {
                    if (zgVarK2 == null) {
                        zgVarK2 = pj6.K();
                        this.k = zgVarK2;
                    }
                    zgVarK2.h(g50Var);
                    this.l = true;
                }
            }
            this.m = g50Var;
        }
        p53 layoutDirection = k63Var.getLayoutDirection();
        if (this.o != layoutDirection) {
            d(layoutDirection);
            this.o = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (rl0Var.h() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((d45) rl0Var.l.l).l(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.l) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        c15 c15VarC = fo2.c(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        pl0 pl0VarV = rl0Var.l.v();
                        zg zgVarK3 = this.k;
                        if (zgVarK3 == null) {
                            zgVarK3 = pj6.K();
                            this.k = zgVarK3;
                        }
                        try {
                            pl0VarV.q(c15VarC, zgVarK3);
                            i(k63Var);
                            pl0VarV.p();
                        } catch (Throwable th) {
                            pl0VarV.p();
                            throw th;
                        }
                    } else {
                        i(k63Var);
                    }
                }
            } catch (Throwable th2) {
                ((d45) rl0Var.l.l).l(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((d45) rl0Var.l.l).l(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long h();

    public abstract void i(k63 k63Var);

    public void d(p53 p53Var) {
    }
}
