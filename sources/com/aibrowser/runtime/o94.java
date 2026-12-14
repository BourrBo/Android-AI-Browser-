package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class o94 implements hi0 {
    public static final String l = "S";
    public static final String m = "D";
    private final vh0 k;

    public o94() {
        this.k = new vh0();
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public w94 d() {
        vh0 vh0Var = this.k;
        ci0 ci0Var = ci0.g0;
        rh0 rh0Var = (rh0) vh0Var.l0(ci0Var);
        if (rh0Var == null) {
            rh0Var = new rh0();
            bi0 bi0Var = bi0.n;
            rh0Var.f0(bi0Var);
            rh0Var.f0(bi0Var);
            rh0Var.f0(bi0Var);
            this.k.z0(ci0Var, rh0Var);
        }
        return new w94(rh0Var.n0(), ea4.l);
    }

    public String e() {
        String strU0 = this.k.u0(ci0.t4);
        return strU0 == null ? l : strU0;
    }

    public float f() {
        return this.k.q0(ci0.k5, 1.0f);
    }

    public ub4 g() {
        vh0 vh0Var = this.k;
        ci0 ci0Var = ci0.S0;
        rh0 rh0Var = (rh0) vh0Var.l0(ci0Var);
        if (rh0Var == null) {
            rh0Var = new rh0();
            rh0Var.f0(bi0.p);
            this.k.z0(ci0Var, rh0Var);
        }
        rh0 rh0Var2 = new rh0();
        rh0Var2.f0(rh0Var);
        return new ub4(rh0Var2, 0);
    }

    public void h(w94 w94Var) {
        rh0 rh0Var;
        if (w94Var != null) {
            rh0Var = new rh0();
            float[] fArr = w94Var.a;
            rh0Var.k.clear();
            for (float f : fArr) {
                rh0Var.f0(new yh0(f));
            }
            ci0 ci0Var = w94Var.b;
            if (ci0Var != null) {
                rh0Var.f0(ci0Var);
            }
        } else {
            rh0Var = null;
        }
        this.k.z0(ci0.g0, rh0Var);
    }

    public void i(String str) {
        this.k.B0(ci0.t4, str);
    }

    public void k(float f) {
        this.k.x0(ci0.k5, f);
    }

    public void l(rh0 rh0Var) {
        if (rh0Var == null) {
            rh0Var = null;
        }
        this.k.z0(ci0.S0, rh0Var);
    }

    public o94(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
