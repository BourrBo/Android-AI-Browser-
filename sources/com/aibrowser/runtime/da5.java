package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class da5 {
    public static final da5 k;
    public static final da5 l;
    public static final /* synthetic */ da5[] m;

    static {
        da5 da5Var = new da5("PATH", 0);
        k = da5Var;
        da5 da5Var2 = new da5("QUERY", 1);
        l = da5Var2;
        m = new da5[]{da5Var, da5Var2};
    }

    public static da5 valueOf(String str) {
        return (da5) Enum.valueOf(da5.class, str);
    }

    public static da5[] values() {
        return (da5[]) m.clone();
    }
}
