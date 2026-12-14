package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jn0 extends hn0 {
    public final e12 n;

    public jn0(int i, kd0 kd0Var, u21 u21Var, e12 e12Var) {
        super(u21Var, i, kd0Var);
        this.n = e12Var;
    }

    @Override // com.aibrowser.runtime.hn0
    public final Object b(du4 du4Var, g11 g11Var) {
        Object objG = g(new en5(du4Var), g11Var);
        return objG == e31.k ? objG : nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0064 A[RETURN] */
    @Override // com.aibrowser.runtime.hn0, com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) throws Throwable {
        Object objF0;
        int i = this.l;
        e31 e31Var = e31.k;
        if (i == -3) {
            u21 context = g11Var.getContext();
            Boolean bool = Boolean.FALSE;
            byte b = 21;
            tv0 tv0Var = new tv0(b);
            u21 u21Var = this.k;
            u21 u21VarT = !((Boolean) u21Var.S(tv0Var, bool)).booleanValue() ? context.T(u21Var) : b91.u(context, u21Var, false);
            if (qp2.o(u21VarT, context)) {
                Object objG = g(f12Var, g11Var);
                if (objG == e31Var) {
                    return objG;
                }
            } else {
                hq3 hq3Var = hq3.m;
                if (qp2.o(u21VarT.b0(hq3Var), context.b0(hq3Var))) {
                    Object objC = mc8.c(u21VarT, mc8.a(f12Var, g11Var.getContext()), y75.P(u21VarT), new w(b, (g11) null, this), g11Var);
                    if (objC == e31Var) {
                        return objC;
                    }
                } else {
                    objF0 = super.f0(f12Var, g11Var);
                    if (objF0 == e31Var) {
                        return objF0;
                    }
                }
            }
        } else {
            objF0 = super.f0(f12Var, g11Var);
            if (objF0 == e31Var) {
                return objF0;
            }
        }
        return nm6.a;
    }

    public Object g(f12 f12Var, g11 g11Var) {
        Object objF0 = this.n.f0(f12Var, g11Var);
        return objF0 == e31.k ? objF0 : nm6.a;
    }

    @Override // com.aibrowser.runtime.hn0
    public final String toString() {
        return this.n + " -> " + super.toString();
    }
}
