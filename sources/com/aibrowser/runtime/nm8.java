package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nm8 {
    public static kj8 a;

    public static qs2 a(ik6 ik6Var, boolean z, g93 g93Var, int i) {
        boolean z2 = (i & 1) != 0 ? false : z;
        boolean z3 = (i & 2) == 0;
        if ((i & 4) != 0) {
            g93Var = null;
        }
        return new qs2(ik6Var, z3, z2, g93Var != null ? hw2.w(g93Var) : null, 34);
    }
}
