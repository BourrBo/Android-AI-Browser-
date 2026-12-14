package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b84 {
    public static final by0 a = new by0(new tc3((byte) 11));

    public static final lq3 a(lq3 lq3Var) {
        return lq3Var.y0(new c84());
    }

    public static final mf b(z92 z92Var) {
        z92Var.W(282942128);
        nf nfVar = (nf) z92Var.j(a);
        if (nfVar == null) {
            z92Var.p(false);
            return null;
        }
        boolean zF = z92Var.f(nfVar);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            Object mfVar = new mf(nfVar.a, nfVar.b, nfVar.c, nfVar.d);
            z92Var.g0(mfVar);
            objK = mfVar;
        }
        mf mfVar2 = (mf) objK;
        z92Var.p(false);
        return mfVar2;
    }
}
