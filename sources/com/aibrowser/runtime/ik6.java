package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ik6 {
    public static final ik6 k;
    public static final ik6 l;
    public static final /* synthetic */ ik6[] m;

    static {
        ik6 ik6Var = new ik6("SUPERTYPE", 0);
        k = ik6Var;
        ik6 ik6Var2 = new ik6("COMMON", 1);
        l = ik6Var2;
        m = new ik6[]{ik6Var, ik6Var2};
    }

    public static ik6 valueOf(String str) {
        return (ik6) Enum.valueOf(ik6.class, str);
    }

    public static ik6[] values() {
        return (ik6[]) m.clone();
    }
}
