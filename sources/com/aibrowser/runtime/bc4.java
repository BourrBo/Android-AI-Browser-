package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class bc4 implements hi0 {
    public static final String l = "MCR";
    private final vh0 k;

    public bc4() {
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.B0(ci0.Z4, l);
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public int d() {
        return G().r0(ci0.e3, null, -1);
    }

    public kc4 e() {
        vh0 vh0Var = (vh0) G().l0(ci0.W3);
        if (vh0Var != null) {
            return new kc4(vh0Var);
        }
        return null;
    }

    public void f(int i) {
        G().y0(ci0.e3, i);
    }

    public void g(kc4 kc4Var) {
        G().A0(ci0.W3, kc4Var);
    }

    public String toString() {
        return "mcid=" + d();
    }

    public bc4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
