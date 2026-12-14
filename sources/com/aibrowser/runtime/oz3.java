package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oz3 implements pz3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // com.aibrowser.runtime.pz3
    public final boolean a(gf2 gf2Var, i63 i63Var) {
        qz3 qz3Var = i63Var.P.d;
        qz3Var.getClass();
        kq3 kq3VarB1 = qz3Var.b1(rz3.g(16));
        if (kq3VarB1 != null && kq3VarB1.x) {
            if (!kq3VarB1.k.x) {
                rl2.b("visitLocalDescendants called on an unattached node");
            }
            kq3 kq3Var = kq3VarB1.k;
            if ((kq3Var.n & 16) != 0) {
                while (kq3Var != null) {
                    if ((kq3Var.m & 16) != 0) {
                        ?? M = kq3Var;
                        ?? nu3Var = 0;
                        while (M != 0) {
                            if (M instanceof ep4) {
                                if (((ep4) M).D0()) {
                                    gf2Var.m = gf2Var.k.b - 1;
                                    return true;
                                }
                            } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var2 = ((ic1) M).z;
                                int i = 0;
                                while (kq3Var2 != null) {
                                    if ((kq3Var2.m & 16) != 0) {
                                        i++;
                                        if (i == 1) {
                                            M = M;
                                            nu3Var = nu3Var;
                                            nu3Var = nu3Var;
                                            M = kq3Var2;
                                        } else {
                                            if (nu3Var == 0) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var.b(M);
                                                M = 0;
                                            }
                                            nu3Var.b(kq3Var2);
                                        }
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    kq3Var2 = kq3Var2.p;
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                if (i == 1) {
                                    M = M;
                                    nu3Var = nu3Var;
                                } else {
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                            }
                            M = t60.M(nu3Var);
                        }
                    }
                    kq3Var = kq3Var.p;
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.pz3
    public final int b() {
        return 16;
    }

    @Override // com.aibrowser.runtime.pz3
    public final boolean d(i63 i63Var) {
        return true;
    }

    @Override // com.aibrowser.runtime.pz3
    public final void e(i63 i63Var, long j, gf2 gf2Var, int i, boolean z) {
        i63Var.B(j, gf2Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.aibrowser.runtime.pz3
    public final boolean h(kq3 kq3Var) {
        ?? nu3Var = 0;
        while (kq3Var != 0) {
            if (kq3Var instanceof ep4) {
                ((ep4) kq3Var).P();
            } else if ((kq3Var.m & 16) != 0 && (kq3Var instanceof ic1)) {
                kq3 kq3Var2 = ((ic1) kq3Var).z;
                int i = 0;
                nu3Var = nu3Var;
                kq3Var = kq3Var;
                while (kq3Var2 != null) {
                    if ((kq3Var2.m & 16) != 0) {
                        i++;
                        if (i == 1) {
                            nu3Var = nu3Var;
                            kq3Var = kq3Var2;
                        } else {
                            if (nu3Var == 0) {
                                nu3Var = new nu3(0, new kq3[16]);
                            }
                            if (kq3Var != 0) {
                                nu3Var.b(kq3Var);
                                kq3Var = 0;
                            }
                            nu3Var.b(kq3Var2);
                        }
                    }
                    kq3Var2 = kq3Var2.p;
                    nu3Var = nu3Var;
                    kq3Var = kq3Var;
                }
                if (i == 1) {
                }
            }
            kq3Var = t60.M(nu3Var);
        }
        return false;
    }
}
