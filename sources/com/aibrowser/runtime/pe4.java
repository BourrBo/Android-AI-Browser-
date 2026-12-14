package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pe4 {
    public static final pe4 k;
    public static final pe4 l;
    public static final pe4 m;
    public static final /* synthetic */ pe4[] n;

    static {
        pe4 pe4Var = new pe4("NONE", 0);
        k = pe4Var;
        pe4 pe4Var2 = new pe4("ZERO", 1);
        l = pe4Var2;
        pe4 pe4Var3 = new pe4("SPACE", 2);
        m = pe4Var3;
        n = new pe4[]{pe4Var, pe4Var2, pe4Var3};
    }

    public static pe4 valueOf(String str) {
        return (pe4) Enum.valueOf(pe4.class, str);
    }

    public static pe4[] values() {
        return (pe4[]) n.clone();
    }
}
