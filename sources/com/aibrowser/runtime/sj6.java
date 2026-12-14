package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sj6 {
    public static final sj6 k;
    public static final sj6 l;
    public static final sj6 m;
    public static final /* synthetic */ sj6[] n;

    static {
        sj6 sj6Var = new sj6("NOT_NULL", 0);
        k = sj6Var;
        sj6 sj6Var2 = new sj6("NULLABLE", 1);
        l = sj6Var2;
        sj6 sj6Var3 = new sj6("FLEXIBLE", 2);
        m = sj6Var3;
        n = new sj6[]{sj6Var, sj6Var2, sj6Var3};
    }

    public static sj6 valueOf(String str) {
        return (sj6) Enum.valueOf(sj6.class, str);
    }

    public static sj6[] values() {
        return (sj6[]) n.clone();
    }
}
