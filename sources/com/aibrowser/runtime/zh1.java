package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh1 {
    public static final zh1 k;
    public static final zh1 l;
    public static final zh1 m;
    public static final /* synthetic */ zh1[] n;

    static {
        zh1 zh1Var = new zh1("BEFORE", 0);
        k = zh1Var;
        zh1 zh1Var2 = new zh1("ON", 1);
        l = zh1Var2;
        zh1 zh1Var3 = new zh1("AFTER", 2);
        m = zh1Var3;
        n = new zh1[]{zh1Var, zh1Var2, zh1Var3};
    }

    public static zh1 valueOf(String str) {
        return (zh1) Enum.valueOf(zh1.class, str);
    }

    public static zh1[] values() {
        return (zh1[]) n.clone();
    }
}
