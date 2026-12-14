package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xt7 {
    public static final wq3 a = new wq3("StdlibClassFinder", (byte) 0);

    public static final i55 a(pb6 pb6Var, int i) {
        ob6 ob6Var = pb6Var.a;
        hs3 hs3Var = pb6Var.b;
        if (ob6Var.a.l.length() != 0) {
            int iD = hs3Var.d(i);
            if ((i != 0 && iD == hs3Var.d(i - 1)) || (i != ob6Var.a.l.length() && iD == hs3Var.d(i + 1))) {
                return pb6Var.a(i);
            }
        }
        return pb6Var.i(i);
    }
}
