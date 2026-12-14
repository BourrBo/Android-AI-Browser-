package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lm2 {
    public static final lm2 k;
    public static final lm2 l;
    public static final lm2 m;
    public static final /* synthetic */ lm2[] n;

    static {
        lm2 lm2Var = new lm2("Focused", 0);
        k = lm2Var;
        lm2 lm2Var2 = new lm2("UnfocusedEmpty", 1);
        l = lm2Var2;
        lm2 lm2Var3 = new lm2("UnfocusedNotEmpty", 2);
        m = lm2Var3;
        n = new lm2[]{lm2Var, lm2Var2, lm2Var3};
    }

    public static lm2 valueOf(String str) {
        return (lm2) Enum.valueOf(lm2.class, str);
    }

    public static lm2[] values() {
        return (lm2[]) n.clone();
    }
}
