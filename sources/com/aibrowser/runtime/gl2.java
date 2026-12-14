package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gl2 {
    public final nu3 a = new nu3(0, new el2[16]);
    public final hi4 b = ip2.A(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final hi4 d = ip2.A(Boolean.TRUE);

    public final void a(int i, z92 z92Var) {
        z92Var.X(-318043801);
        int i2 = (z92Var.h(this) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A(null);
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                z92Var.W(-144841960);
                boolean zH = z92Var.h(this);
                Object objK2 = z92Var.K();
                if (zH || objK2 == wz7Var) {
                    objK2 = new p22(ku3Var, this, (g11) null);
                    z92Var.g0(objK2);
                }
                rl3.i((o82) objK2, z92Var, this);
                z92Var.p(false);
            } else {
                z92Var.W(-143455237);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new i0(this, i, (byte) 6);
        }
    }
}
