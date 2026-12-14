package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g70 {
    public static final du3 a = b(true);
    public static final du3 b = b(false);
    public static final f70 c = f70.b;

    public static final void a(lq3 lq3Var, z92 z92Var, int i) {
        z92Var.X(-211209833);
        int i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(z92Var.T);
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            zl4 zl4VarL = z92Var.l();
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, c);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new i0(lq3Var, i, b2);
        }
    }

    public static final du3 b(boolean z) {
        du3 du3Var = new du3(9);
        x30 x30Var = lr0.l;
        du3Var.n(x30Var, new j70(x30Var, z));
        x30 x30Var2 = lr0.m;
        du3Var.n(x30Var2, new j70(x30Var2, z));
        x30 x30Var3 = lr0.n;
        du3Var.n(x30Var3, new j70(x30Var3, z));
        x30 x30Var4 = lr0.o;
        du3Var.n(x30Var4, new j70(x30Var4, z));
        x30 x30Var5 = lr0.p;
        du3Var.n(x30Var5, new j70(x30Var5, z));
        x30 x30Var6 = lr0.q;
        du3Var.n(x30Var6, new j70(x30Var6, z));
        x30 x30Var7 = lr0.r;
        du3Var.n(x30Var7, new j70(x30Var7, z));
        x30 x30Var8 = lr0.s;
        du3Var.n(x30Var8, new j70(x30Var8, z));
        x30 x30Var9 = lr0.t;
        du3Var.n(x30Var9, new j70(x30Var9, z));
        return du3Var;
    }

    public static final am3 c(x30 x30Var, boolean z) {
        am3 am3Var = (am3) (z ? a : b).g(x30Var);
        return am3Var == null ? new j70(x30Var, z) : am3Var;
    }

    public static final void d(tm4 tm4Var, um4 um4Var, vl3 vl3Var, p53 p53Var, int i, int i2, x30 x30Var) {
        x30 x30Var2;
        Object objJ = vl3Var.J();
        e70 e70Var = objJ instanceof e70 ? (e70) objJ : null;
        tm4.g(tm4Var, um4Var, ((e70Var == null || (x30Var2 = e70Var.y) == null) ? x30Var : x30Var2).a((((long) um4Var.k) << 32) | (((long) um4Var.l) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), p53Var));
    }
}
