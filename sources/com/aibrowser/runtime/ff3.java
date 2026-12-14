package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ff3 {
    public static mx4 a(long j, Object obj) {
        mx4 mx4Var = (mx4) ((so2) fn6.h(j, obj));
        if (mx4Var.e()) {
            return mx4Var;
        }
        int size = mx4Var.size();
        mx4 mx4VarG = mx4Var.g(size == 0 ? 10 : size * 2);
        fn6.o(obj, j, mx4VarG);
        return mx4VarG;
    }
}
