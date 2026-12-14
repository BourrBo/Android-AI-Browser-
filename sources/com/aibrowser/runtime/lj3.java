package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lj3 {
    public static final lj3 k;
    public static final lj3 l;
    public static final lj3 m;
    public static final /* synthetic */ lj3[] n;

    static {
        lj3 lj3Var = new lj3("IsPlacedInLookahead", 0);
        k = lj3Var;
        lj3 lj3Var2 = new lj3("IsPlacedInApproach", 1);
        l = lj3Var2;
        lj3 lj3Var3 = new lj3("IsNotPlaced", 2);
        m = lj3Var3;
        n = new lj3[]{lj3Var, lj3Var2, lj3Var3};
    }

    public static lj3 valueOf(String str) {
        return (lj3) Enum.valueOf(lj3.class, str);
    }

    public static lj3[] values() {
        return (lj3[]) n.clone();
    }
}
