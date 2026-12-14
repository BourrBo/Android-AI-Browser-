package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lp2 {
    public static final lp2 k;
    public static final lp2 l;
    public static final /* synthetic */ lp2[] m;

    static {
        lp2 lp2Var = new lp2("Min", 0);
        k = lp2Var;
        lp2 lp2Var2 = new lp2("Max", 1);
        l = lp2Var2;
        m = new lp2[]{lp2Var, lp2Var2};
    }

    public static lp2 valueOf(String str) {
        return (lp2) Enum.valueOf(lp2.class, str);
    }

    public static lp2[] values() {
        return (lp2[]) m.clone();
    }
}
