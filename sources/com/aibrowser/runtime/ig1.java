package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ig1 {
    public static final ig1 k;
    public static final ig1 l;
    public static final /* synthetic */ ig1[] m;

    static {
        ig1 ig1Var = new ig1("STABLE", 0);
        k = ig1Var;
        ig1 ig1Var2 = new ig1("UNSTABLE", 1);
        l = ig1Var2;
        m = new ig1[]{ig1Var, ig1Var2};
    }

    public static ig1 valueOf(String str) {
        return (ig1) Enum.valueOf(ig1.class, str);
    }

    public static ig1[] values() {
        return (ig1[]) m.clone();
    }
}
