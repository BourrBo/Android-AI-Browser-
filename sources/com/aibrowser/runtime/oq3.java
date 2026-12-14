package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface oq3 extends hc1 {
    default dr8 a0() {
        return nq1.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.aibrowser.runtime.hc1, com.aibrowser.runtime.oq3] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    default Object i() {
        jz3 jz3Var;
        kq3 kq3Var = (kq3) this;
        if (!kq3Var.k.x) {
            rl2.a("ModifierLocal accessed from an unattached node");
        }
        if (!kq3Var.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var2 = kq3Var.k.o;
        i63 i63VarQ = t60.Q(this);
        while (true) {
            px4 px4Var = ms7.a;
            if (i63VarQ == null) {
                return px4Var.a.a();
            }
            if ((i63VarQ.P.f.n & 32) != 0) {
                while (kq3Var2 != null) {
                    if ((kq3Var2.m & 32) != 0) {
                        ?? M = kq3Var2;
                        ?? nu3Var = 0;
                        while (M != 0) {
                            if (M instanceof oq3) {
                                oq3 oq3Var = (oq3) M;
                                if (oq3Var.a0().a(px4Var)) {
                                    return oq3Var.a0().b(px4Var);
                                }
                            } else if ((M.m & 32) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var3 = ((ic1) M).z;
                                int i = 0;
                                M = M;
                                nu3Var = nu3Var;
                                while (kq3Var3 != null) {
                                    if ((kq3Var3.m & 32) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nu3Var = nu3Var;
                                            M = kq3Var3;
                                        } else {
                                            if (nu3Var == 0) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var.b(M);
                                                M = 0;
                                            }
                                            nu3Var.b(kq3Var3);
                                        }
                                    }
                                    kq3Var3 = kq3Var3.p;
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                if (i == 1) {
                                }
                            }
                            M = t60.M(nu3Var);
                        }
                    }
                    kq3Var2 = kq3Var2.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var2 = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
    }
}
