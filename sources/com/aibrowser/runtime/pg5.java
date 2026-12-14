package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pg5 {
    public static final pg5 k;
    public static final pg5 l;
    public static final /* synthetic */ pg5[] m;

    static {
        pg5 pg5Var = new pg5("INSPECTION", 0);
        k = pg5Var;
        pg5 pg5Var2 = new pg5("SEARCH", 1);
        l = pg5Var2;
        m = new pg5[]{pg5Var, pg5Var2};
    }

    public static pg5 valueOf(String str) {
        return (pg5) Enum.valueOf(pg5.class, str);
    }

    public static pg5[] values() {
        return (pg5[]) m.clone();
    }
}
