package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pk4 {
    public static final pk4 k;
    public static final pk4 l;
    public static final pk4 m;
    public static final pk4 n;
    public static final pk4 o;
    public static final pk4 p;
    public static final pk4 q;
    public static final /* synthetic */ pk4[] r;

    static {
        pk4 pk4Var = new pk4("Invalid", 0);
        k = pk4Var;
        pk4 pk4Var2 = new pk4("Cancelled", 1);
        l = pk4Var2;
        pk4 pk4Var3 = new pk4("InitialPending", 2);
        m = pk4Var3;
        pk4 pk4Var4 = new pk4("RecomposePending", 3);
        n = pk4Var4;
        pk4 pk4Var5 = new pk4("Recomposing", 4);
        o = pk4Var5;
        pk4 pk4Var6 = new pk4("ApplyPending", 5);
        p = pk4Var6;
        pk4 pk4Var7 = new pk4("Applied", 6);
        q = pk4Var7;
        r = new pk4[]{pk4Var, pk4Var2, pk4Var3, pk4Var4, pk4Var5, pk4Var6, pk4Var7};
    }

    public static pk4 valueOf(String str) {
        return (pk4) Enum.valueOf(pk4.class, str);
    }

    public static pk4[] values() {
        return (pk4[]) r.clone();
    }
}
