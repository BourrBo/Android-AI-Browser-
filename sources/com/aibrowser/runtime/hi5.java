package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi5 {
    public static final hi5 k;
    public static final hi5 l;
    public static final hi5 m;
    public static final hi5 n;
    public static final /* synthetic */ hi5[] o;

    static {
        hi5 hi5Var = new hi5("UNKNOWN", 0);
        k = hi5Var;
        hi5 hi5Var2 = new hi5("CHECKING", 1);
        l = hi5Var2;
        hi5 hi5Var3 = new hi5("READY", 2);
        m = hi5Var3;
        hi5 hi5Var4 = new hi5("UNREACHABLE", 3);
        n = hi5Var4;
        o = new hi5[]{hi5Var, hi5Var2, hi5Var3, hi5Var4};
    }

    public static hi5 valueOf(String str) {
        return (hi5) Enum.valueOf(hi5.class, str);
    }

    public static hi5[] values() {
        return (hi5[]) o.clone();
    }
}
