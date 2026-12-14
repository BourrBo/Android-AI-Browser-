package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l63 {
    public static final zc1 a = b91.h();

    public static final q84 a(i63 i63Var) {
        q84 q84Var = i63Var.x;
        if (q84Var != null) {
            return q84Var;
        }
        rl2.c("LayoutNode should be attached to an owner");
        lw.m();
        return null;
    }
}
