package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class co6 {
    public static final co6 k;
    public static final co6 l;
    public static final co6 m;
    public static final /* synthetic */ co6[] n;

    static {
        co6 co6Var = new co6("SAFE", 0);
        k = co6Var;
        co6 co6Var2 = new co6("CAUTION", 1);
        l = co6Var2;
        co6 co6Var3 = new co6("BLOCK", 2);
        m = co6Var3;
        n = new co6[]{co6Var, co6Var2, co6Var3};
    }

    public static co6 valueOf(String str) {
        return (co6) Enum.valueOf(co6.class, str);
    }

    public static co6[] values() {
        return (co6[]) n.clone();
    }
}
