package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xs1 {
    public static final xs1 k;
    public static final xs1 l;
    public static final xs1 m;
    public static final /* synthetic */ xs1[] n;

    static {
        xs1 xs1Var = new xs1("PreEnter", 0);
        k = xs1Var;
        xs1 xs1Var2 = new xs1("Visible", 1);
        l = xs1Var2;
        xs1 xs1Var3 = new xs1("PostExit", 2);
        m = xs1Var3;
        n = new xs1[]{xs1Var, xs1Var2, xs1Var3};
    }

    public static xs1 valueOf(String str) {
        return (xs1) Enum.valueOf(xs1.class, str);
    }

    public static xs1[] values() {
        return (xs1[]) n.clone();
    }
}
