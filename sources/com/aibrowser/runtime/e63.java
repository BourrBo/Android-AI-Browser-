package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e63 {
    public static final e63 k;
    public static final e63 l;
    public static final e63 m;
    public static final e63 n;
    public static final e63 o;
    public static final /* synthetic */ e63[] p;

    static {
        e63 e63Var = new e63("Measuring", 0);
        k = e63Var;
        e63 e63Var2 = new e63("LookaheadMeasuring", 1);
        l = e63Var2;
        e63 e63Var3 = new e63("LayingOut", 2);
        m = e63Var3;
        e63 e63Var4 = new e63("LookaheadLayingOut", 3);
        n = e63Var4;
        e63 e63Var5 = new e63("Idle", 4);
        o = e63Var5;
        p = new e63[]{e63Var, e63Var2, e63Var3, e63Var4, e63Var5};
    }

    public static e63 valueOf(String str) {
        return (e63) Enum.valueOf(e63.class, str);
    }

    public static e63[] values() {
        return (e63[]) p.clone();
    }
}
