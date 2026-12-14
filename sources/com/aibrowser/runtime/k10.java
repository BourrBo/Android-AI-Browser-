package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k10 {
    public static final k10 k;
    public static final k10 l;
    public static final /* synthetic */ k10[] m;

    static {
        k10 k10Var = new k10("EXPORT", 0);
        k = k10Var;
        k10 k10Var2 = new k10("RESTORE", 1);
        l = k10Var2;
        m = new k10[]{k10Var, k10Var2};
    }

    public static k10 valueOf(String str) {
        return (k10) Enum.valueOf(k10.class, str);
    }

    public static k10[] values() {
        return (k10[]) m.clone();
    }
}
