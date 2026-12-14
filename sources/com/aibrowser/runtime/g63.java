package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g63 {
    public static final g63 k;
    public static final g63 l;
    public static final g63 m;
    public static final /* synthetic */ g63[] n;

    static {
        g63 g63Var = new g63("InMeasureBlock", 0);
        k = g63Var;
        g63 g63Var2 = new g63("InLayoutBlock", 1);
        l = g63Var2;
        g63 g63Var3 = new g63("NotUsed", 2);
        m = g63Var3;
        n = new g63[]{g63Var, g63Var2, g63Var3};
    }

    public static g63 valueOf(String str) {
        return (g63) Enum.valueOf(g63.class, str);
    }

    public static g63[] values() {
        return (g63[]) n.clone();
    }
}
