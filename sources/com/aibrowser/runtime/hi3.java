package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi3 {
    public static final hi3 k;
    public static final hi3 l;
    public static final hi3 m;
    public static final /* synthetic */ hi3[] n;

    static {
        hi3 hi3Var = new hi3("SETUP", 0);
        k = hi3Var;
        hi3 hi3Var2 = new hi3("CHANGE", 1);
        l = hi3Var2;
        hi3 hi3Var3 = new hi3("DISABLE", 2);
        m = hi3Var3;
        n = new hi3[]{hi3Var, hi3Var2, hi3Var3};
    }

    public static hi3 valueOf(String str) {
        return (hi3) Enum.valueOf(hi3.class, str);
    }

    public static hi3[] values() {
        return (hi3[]) n.clone();
    }
}
