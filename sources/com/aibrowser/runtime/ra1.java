package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ra1 {
    public boolean c;
    public float e;
    public int a = -1;
    public final nu3 b = new nu3(0, new ja3[16]);
    public int d = -1;

    public static int a(u73 u73Var, boolean z) {
        c74 c74Var = c74.k;
        if (z) {
            v73 v73Var = (v73) is0.N0(u73Var.n);
            return (u73Var.r == c74Var ? v73Var.s : v73Var.t) + 1;
        }
        v73 v73Var2 = (v73) is0.D0(u73Var.n);
        return (u73Var.r == c74Var ? v73Var2.s : v73Var2.t) - 1;
    }
}
