package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g31 {
    public static final g31 k;
    public static final g31 l;
    public static final g31 m;
    public static final g31 n;
    public static final /* synthetic */ g31[] o;

    static {
        g31 g31Var = new g31("DEFAULT", 0);
        k = g31Var;
        g31 g31Var2 = new g31("LAZY", 1);
        l = g31Var2;
        g31 g31Var3 = new g31("ATOMIC", 2);
        m = g31Var3;
        g31 g31Var4 = new g31("UNDISPATCHED", 3);
        n = g31Var4;
        o = new g31[]{g31Var, g31Var2, g31Var3, g31Var4};
    }

    public static g31 valueOf(String str) {
        return (g31) Enum.valueOf(g31.class, str);
    }

    public static g31[] values() {
        return (g31[]) o.clone();
    }
}
