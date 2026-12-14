package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gm3 {
    public static final gm3 k;
    public static final gm3 l;
    public static final /* synthetic */ gm3[] m;

    static {
        gm3 gm3Var = new gm3("Min", 0);
        k = gm3Var;
        gm3 gm3Var2 = new gm3("Max", 1);
        l = gm3Var2;
        m = new gm3[]{gm3Var, gm3Var2};
    }

    public static gm3 valueOf(String str) {
        return (gm3) Enum.valueOf(gm3.class, str);
    }

    public static gm3[] values() {
        return (gm3[]) m.clone();
    }
}
