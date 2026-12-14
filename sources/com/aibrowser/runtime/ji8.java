package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ji8 {
    public static final Object a(yi2 yi2Var, k3 k3Var) {
        Object obj = yi2Var.r.a.get(k3Var);
        if (obj != null) {
            return obj;
        }
        Object obj2 = yi2Var.t.n.a.get(k3Var);
        return obj2 == null ? k3Var.a : obj2;
    }

    public static final Object b(a74 a74Var, k3 k3Var) {
        Object obj = a74Var.j.a.get(k3Var);
        return obj == null ? k3Var.a : obj;
    }
}
