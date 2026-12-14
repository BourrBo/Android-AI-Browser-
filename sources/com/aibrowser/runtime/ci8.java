package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ci8 {
    public static final Object a(tt3 tt3Var) {
        if (tt3Var.i()) {
            zu3.n("List is empty.");
            return null;
        }
        int i = tt3Var.b - 1;
        Object objG = tt3Var.g(i);
        tt3Var.l(i);
        return objG;
    }
}
