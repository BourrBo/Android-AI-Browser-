package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b31 {
    public static final b31 k;
    public static final b31 l;
    public static final b31 m;
    public static final b31 n;
    public static final b31 o;
    public static final /* synthetic */ b31[] p;

    static {
        b31 b31Var = new b31("CPU_ACQUIRED", 0);
        k = b31Var;
        b31 b31Var2 = new b31("BLOCKING", 1);
        l = b31Var2;
        b31 b31Var3 = new b31("PARKING", 2);
        m = b31Var3;
        b31 b31Var4 = new b31("DORMANT", 3);
        n = b31Var4;
        b31 b31Var5 = new b31("TERMINATED", 4);
        o = b31Var5;
        p = new b31[]{b31Var, b31Var2, b31Var3, b31Var4, b31Var5};
    }

    public static b31 valueOf(String str) {
        return (b31) Enum.valueOf(b31.class, str);
    }

    public static b31[] values() {
        return (b31[]) p.clone();
    }
}
