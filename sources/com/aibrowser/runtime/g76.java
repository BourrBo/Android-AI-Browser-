package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g76 {
    public static final g76 k;
    public static final g76 l;
    public static final g76 m;
    public static final g76 n;
    public static final /* synthetic */ g76[] o;

    static {
        g76 g76Var = new g76("Start", 0);
        k = g76Var;
        g76 g76Var2 = new g76("End", 1);
        l = g76Var2;
        g76 g76Var3 = new g76("Inner", 2);
        m = g76Var3;
        g76 g76Var4 = new g76("NotByUser", 3);
        n = g76Var4;
        o = new g76[]{g76Var, g76Var2, g76Var3, g76Var4};
    }

    public static g76 valueOf(String str) {
        return (g76) Enum.valueOf(g76.class, str);
    }

    public static g76[] values() {
        return (g76[]) o.clone();
    }
}
