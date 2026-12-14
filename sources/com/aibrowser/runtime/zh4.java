package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh4 {
    public static final zh4 k;
    public static final zh4 l;
    public static final zh4 m;
    public static final /* synthetic */ zh4[] n;

    static {
        zh4 zh4Var = new zh4("ALL", 0);
        k = zh4Var;
        zh4 zh4Var2 = new zh4("ONLY_NON_SYNTHESIZED", 1);
        l = zh4Var2;
        zh4 zh4Var3 = new zh4("NONE", 2);
        m = zh4Var3;
        n = new zh4[]{zh4Var, zh4Var2, zh4Var3};
    }

    public static zh4 valueOf(String str) {
        return (zh4) Enum.valueOf(zh4.class, str);
    }

    public static zh4[] values() {
        return (zh4[]) n.clone();
    }
}
