package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ss2 {
    public static final ss2 k;
    public static final ss2 l;
    public static final ss2 m;
    public static final /* synthetic */ ss2[] n;

    static {
        ss2 ss2Var = new ss2("INFLEXIBLE", 0);
        k = ss2Var;
        ss2 ss2Var2 = new ss2("FLEXIBLE_UPPER_BOUND", 1);
        l = ss2Var2;
        ss2 ss2Var3 = new ss2("FLEXIBLE_LOWER_BOUND", 2);
        m = ss2Var3;
        n = new ss2[]{ss2Var, ss2Var2, ss2Var3};
    }

    public static ss2 valueOf(String str) {
        return (ss2) Enum.valueOf(ss2.class, str);
    }

    public static ss2[] values() {
        return (ss2[]) n.clone();
    }
}
