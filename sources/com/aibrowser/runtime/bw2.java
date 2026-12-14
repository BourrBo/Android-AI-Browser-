package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bw2 {
    public static final bw2 k;
    public static final bw2 l;
    public static final bw2 m;
    public static final bw2 n;
    public static final bw2 o;
    public static final /* synthetic */ bw2[] p;

    static {
        bw2 bw2Var = new bw2("HIDDEN", 0);
        k = bw2Var;
        bw2 bw2Var2 = new bw2("VISIBLE", 1);
        l = bw2Var2;
        bw2 bw2Var3 = new bw2("DEPRECATED_LIST_METHODS", 2);
        m = bw2Var3;
        bw2 bw2Var4 = new bw2("NOT_CONSIDERED", 3);
        n = bw2Var4;
        bw2 bw2Var5 = new bw2("DROP", 4);
        o = bw2Var5;
        p = new bw2[]{bw2Var, bw2Var2, bw2Var3, bw2Var4, bw2Var5};
    }

    public static bw2 valueOf(String str) {
        return (bw2) Enum.valueOf(bw2.class, str);
    }

    public static bw2[] values() {
        return (bw2[]) p.clone();
    }
}
