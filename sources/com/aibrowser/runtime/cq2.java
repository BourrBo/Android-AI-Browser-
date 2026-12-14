package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 {
    public static final cq2 k;
    public static final cq2 l;
    public static final cq2 m;
    public static final cq2 n;
    public static final /* synthetic */ cq2[] o;

    static {
        cq2 cq2Var = new cq2("LookaheadMeasurement", 0);
        k = cq2Var;
        cq2 cq2Var2 = new cq2("LookaheadPlacement", 1);
        l = cq2Var2;
        cq2 cq2Var3 = new cq2("Measurement", 2);
        m = cq2Var3;
        cq2 cq2Var4 = new cq2("Placement", 3);
        n = cq2Var4;
        o = new cq2[]{cq2Var, cq2Var2, cq2Var3, cq2Var4};
    }

    public static cq2 valueOf(String str) {
        return (cq2) Enum.valueOf(cq2.class, str);
    }

    public static cq2[] values() {
        return (cq2[]) o.clone();
    }
}
