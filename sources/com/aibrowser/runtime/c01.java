package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c01 {
    public static final c01 k;
    public static final c01 l;
    public static final /* synthetic */ c01[] m;

    static {
        c01 c01Var = new c01("VIEW_APPEAR", 0);
        k = c01Var;
        c01 c01Var2 = new c01("VIEW_DISAPPEAR", 1);
        l = c01Var2;
        m = new c01[]{c01Var, c01Var2};
    }

    public static c01 valueOf(String str) {
        return (c01) Enum.valueOf(c01.class, str);
    }

    public static c01[] values() {
        return (c01[]) m.clone();
    }
}
