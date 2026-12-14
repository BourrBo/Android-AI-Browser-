package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class se6 {
    public static final se6 k;
    public static final se6 l;
    public static final se6 m;
    public static final /* synthetic */ se6[] n;

    static {
        se6 se6Var = new se6("Uninitialized", 0);
        k = se6Var;
        se6 se6Var2 = new se6("Detached", 1);
        l = se6Var2;
        se6 se6Var3 = new se6("Attached", 2);
        m = se6Var3;
        n = new se6[]{se6Var, se6Var2, se6Var3};
    }

    public static se6 valueOf(String str) {
        return (se6) Enum.valueOf(se6.class, str);
    }

    public static se6[] values() {
        return (se6[]) n.clone();
    }
}
